# Mini Test Framework

A lightweight unit test framework built using Java Reflection API, inspired by JUnit.

## Features

- Custom annotations: `@Test`, `@BeforeEach`, `@AfterEach`, `@BeforeAll`, `@AfterAll`, `@Disabled`, `@DisplayName`, `@Timeout`
- Assertion methods: `assertEquals`, `assertNotEquals`, `assertTrue`, `assertFalse`, `assertNull`, `assertNotNull`, `assertThrows`, `assertArrayEquals`
- Automatic test discovery via reflection
- Proper lifecycle management (BeforeAll → BeforeEach → Test → AfterEach → AfterAll)
- Timeout support for individual tests
- Color-coded test results (green=pass, red=fail, yellow=skip)
- Includes sample tests for a Calculator class

## Build & Run

```bash
make build    # Compile
make run      # Compile and run all tests
make clean    # Remove compiled files
```

## Requirements

- Java 17+

<sub><sup>Originally developed and tested locally during learning. Later organized and pushed to GitHub for portfolio visibility.</sup></sub>
