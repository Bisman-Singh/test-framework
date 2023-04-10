JAVAC = javac
JAVA = java
SRC_DIR = src
OUT_DIR = out
SOURCES = $(shell find $(SRC_DIR) -name '*.java')

.PHONY: build run clean

build:
	@mkdir -p $(OUT_DIR)
	$(JAVAC) --release 17 -d $(OUT_DIR) $(SOURCES)
	@echo "Build successful."

run: build
	$(JAVA) -cp $(OUT_DIR) Main

clean:
	rm -rf $(OUT_DIR)
	@echo "Cleaned."
