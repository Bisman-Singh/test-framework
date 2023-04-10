import annotations.*;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class TestRunner {

    private final TestResult result = new TestResult();

    public TestResult runAll(Class<?>... testClasses) {
        long startTime = System.currentTimeMillis();
        for (Class<?> clazz : testClasses) {
            runTestClass(clazz);
        }
        result.setTotalDurationMs(System.currentTimeMillis() - startTime);
        return result;
    }

    private void runTestClass(Class<?> clazz) {
        String className = clazz.getSimpleName();

        List<Method> beforeAllMethods = new ArrayList<>();
        List<Method> afterAllMethods = new ArrayList<>();
        List<Method> beforeEachMethods = new ArrayList<>();
        List<Method> afterEachMethods = new ArrayList<>();
        List<Method> testMethods = new ArrayList<>();

        for (Method m : clazz.getDeclaredMethods()) {
            m.setAccessible(true);
            if (m.isAnnotationPresent(BeforeAll.class))  beforeAllMethods.add(m);
            if (m.isAnnotationPresent(AfterAll.class))   afterAllMethods.add(m);
            if (m.isAnnotationPresent(BeforeEach.class)) beforeEachMethods.add(m);
            if (m.isAnnotationPresent(AfterEach.class))  afterEachMethods.add(m);
            if (m.isAnnotationPresent(Test.class))       testMethods.add(m);
        }

        try {
            for (Method m : beforeAllMethods) {
                if (Modifier.isStatic(m.getModifiers())) {
                    m.invoke(null);
                }
            }
        } catch (Exception e) {
            result.addEntry(className, "@BeforeAll", null,
                TestResult.Status.ERROR, 0, "BeforeAll failed: " + e.getCause());
            return;
        }

        for (Method testMethod : testMethods) {
            String testName = testMethod.getName();
            DisplayName dn = testMethod.getAnnotation(DisplayName.class);
            String displayName = dn != null ? dn.value() : null;

            if (testMethod.isAnnotationPresent(Disabled.class)) {
                Disabled disabled = testMethod.getAnnotation(Disabled.class);
                String reason = disabled.value().isEmpty() ? "Disabled" : disabled.value();
                result.addEntry(className, testName, displayName,
                    TestResult.Status.SKIPPED, 0, reason);
                continue;
            }

            long start = System.currentTimeMillis();
            try {
                Object instance = clazz.getDeclaredConstructor().newInstance();

                for (Method m : beforeEachMethods) {
                    m.invoke(instance);
                }

                Timeout timeout = testMethod.getAnnotation(Timeout.class);
                if (timeout != null) {
                    runWithTimeout(testMethod, instance, timeout.value());
                } else {
                    testMethod.invoke(instance);
                }

                for (Method m : afterEachMethods) {
                    m.invoke(instance);
                }

                long duration = System.currentTimeMillis() - start;
                result.addEntry(className, testName, displayName,
                    TestResult.Status.PASSED, duration, null);

            } catch (Exception e) {
                long duration = System.currentTimeMillis() - start;
                Throwable cause = e.getCause() != null ? e.getCause() : e;

                if (cause instanceof Assert.AssertionError) {
                    result.addEntry(className, testName, displayName,
                        TestResult.Status.FAILED, duration, cause.getMessage());
                } else if (cause instanceof TimeoutException) {
                    result.addEntry(className, testName, displayName,
                        TestResult.Status.FAILED, duration, "Timed out");
                } else {
                    result.addEntry(className, testName, displayName,
                        TestResult.Status.ERROR, duration, cause.getClass().getName() + ": " + cause.getMessage());
                }
            }
        }

        try {
            for (Method m : afterAllMethods) {
                if (Modifier.isStatic(m.getModifiers())) {
                    m.invoke(null);
                }
            }
        } catch (Exception e) {
            result.addEntry(className, "@AfterAll", null,
                TestResult.Status.ERROR, 0, "AfterAll failed: " + e.getCause());
        }
    }

    private void runWithTimeout(Method method, Object instance, long timeoutMs) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<?> future = executor.submit(() -> {
            try {
                method.invoke(instance);
            } catch (Exception e) {
                throw new RuntimeException(e.getCause() != null ? e.getCause() : e);
            }
        });
        try {
            future.get(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            future.cancel(true);
            throw new java.lang.reflect.InvocationTargetException(new TimeoutException("Test timed out after " + timeoutMs + "ms"));
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException rt && rt.getCause() != null) {
                throw new java.lang.reflect.InvocationTargetException(rt.getCause());
            }
            throw new java.lang.reflect.InvocationTargetException(cause);
        } finally {
            executor.shutdownNow();
        }
    }
}
