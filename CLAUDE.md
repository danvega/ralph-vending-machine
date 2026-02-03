# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Java vending machine application built with Maven. Uses Java 25. No frameworks — plain Java.

## Build Commands

```bash
./mvnw compile -q          # Compile
./mvnw test -q             # Run all tests
./mvnw compile -q && ./mvnw test -q   # Compile and test (used by ralph.sh)
```

No Maven wrapper (`mvnw`) is included yet — it will need to be generated before building.

## Architecture

This is a skeleton project under `dev.danvega` group. Source code goes in `src/main/java/`, tests in `src/test/java/`. No dependencies or test framework are declared in `pom.xml` yet.

## Automated Development Workflow

`ralph.sh` drives iterative development: it reads `PRD.md` for requirements, tracks completed work in `progress.txt`, and calls Claude to implement one task per iteration, verifying compilation and tests pass before committing.


## Testing

### Stack
- JUnit 6
- AssertJ for assertions
- Mockito for mocking (when needed)

### Conventions
- Test classes in `src/test/java` mirroring main package structure
- Test class naming: `{ClassName}Test.java`
- Test method naming: `methodName_scenario_expectedResult`
- Use @DisplayName for readable test names
- Given/When/Then comments for clarity

### Example
```java
class SlotTest {

    @Test
    @DisplayName("isInStock returns true when quantity is greater than zero")
    void isInStock_withPositiveQuantity_returnsTrue() {
        // Given
        var slot = new Slot(Product.COLA, 5);
        
        // When
        boolean result = slot.isInStock();
        
        // Then
        assertThat(result).isTrue();
    }
    
    @Test
    @DisplayName("decrementQuantity reduces quantity by one")
    void decrementQuantity_whenInStock_reducesQuantity() {
        // Given
        var slot = new Slot(Product.COLA, 3);
        
        // When
        slot.decrementQuantity();
        
        // Then
        assertThat(slot.getQuantity()).isEqualTo(2);
    }
}
```

### What to Test
- Public methods with logic
- Edge cases (empty, null, zero, negative)
- Error conditions
- Skip trivial getters/setters and simple enums without methods