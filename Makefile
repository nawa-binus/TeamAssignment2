MAIN    ?= PlaylistArray
SRC     := $(MAIN).java
OUT     := out
JAVAC   := javac
JAVA    := java
ARGS    ?=

.PHONY: all run clean quick

all: $(OUT)/$(MAIN).class

$(OUT)/$(MAIN).class: $(SRC)
	@mkdir -p $(OUT)
	$(JAVAC) -d $(OUT) $(SRC)

run: all
	$(JAVA) -cp $(OUT) $(MAIN) $(ARGS)

# Java 11+: run the source directly without a compile step
quick:
	$(JAVA) $(SRC) $(ARGS)

clean:
	rm -rf $(OUT)
