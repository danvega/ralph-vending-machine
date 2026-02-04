# Vending Machine

A Java console application built entirely by Claude Code using the **Ralph Loop** — an iterative, autonomous development 
workflow where each task is executed in a fresh context window.

This project is a working demo of the pattern. The vending machine itself is straightforward; the interesting part is *how* it was built.

## The Ralph Loop

Ralph is a bash-driven workflow that breaks a PRD into single-task iterations, each executed by Claude Code with a clean context. State persists in files (`progress.txt`, `PRD.md`) and git — not in Claude's memory.

```
Iteration 1: Fresh Claude → reads PRD + progress → implements task → commits → exits
Iteration 2: Fresh Claude → reads PRD + progress → sees what's done → next task → exits
Iteration 3: Fresh Claude → ...
```

This solves context rot. In a long-running session, Claude's context fills up after 30-50 minutes of accumulated file reads, edits, and tool calls. Decisions get forgotten, mistakes compound. Ralph sidesteps this entirely — every iteration starts clean, with only the PRD and a short progress log as input.

### When to use what

| Approach | Best for |
|---|---|
| Plan mode | Single feature, short session, you're watching |
| Tasks feature | Multi-step work within one session, you're available to course-correct |
| Ralph Loop | Large PRDs, AFK coding, overnight runs, tasks that span hours |

### Scripts

- **`ralph.sh <n>`** — Runs up to `n` iterations autonomously with `--dangerously-skip-permissions`. Stops early if the PRD is complete.
- **`ralph-once.sh`** — Runs a single iteration with `--permission-mode acceptEdits` (safer, prompts for non-edit actions).

## Quick Start

```bash
# Prerequisites: Java 25, Maven wrapper included
./mvnw compile -q
./mvnw exec:java -Dexec.mainClass=dev.danvega.Application -q

# Run tests
./mvnw test -q
```

## How it works

Interactive console menu with 6 options:

1. **View Products** — Formatted table with prices and stock status
2. **Insert Money** — Add funds with input validation
3. **Purchase Product** — Select by number, pattern-matched result (success/insufficient funds/out of stock)
4. **Check Balance** — Display current balance
5. **Get Change** — Return remaining balance
6. **Exit** — Returns any remaining balance and exits

7 products (Cola, Diet Cola, Water, Orange Juice, Chips, Candy Bar, Gum) each starting with 10 in stock.

## Project Structure

```
src/main/java/dev/danvega/
├── Application.java      # CLI entry point, menu loop, I/O
├── VendingMachine.java   # Core logic: balance, inventory, purchasing
├── Product.java          # Enum: name + price
├── Slot.java             # Quantity tracking, stock status
├── PurchaseResult.java   # Sealed interface: Success | InsufficientFunds | OutOfStock
└── MenuOption.java       # Menu enum with fromNumber() lookup

src/test/java/dev/danvega/
├── VendingMachineTest.java  # 21 tests: purchases, balance, edge cases
├── SlotTest.java            # 4 tests: decrement boundaries, negative qty
└── MenuOptionTest.java      # 2 tests: lookup valid/invalid

ralph.sh          # Multi-iteration autonomous loop
ralph-once.sh     # Single iteration, safer permissions
PRD.md            # Task list (all 13 checked off)
progress.txt      # Iteration-by-iteration log
```

## Ralph Loop Setup (for your own projects)

1. Write a `PRD.md` with a checkbox task list
2. Create an empty `progress.txt`
3. Add a `CLAUDE.md` with build commands and project conventions
4. Run `./ralph.sh 20` and walk away

The loop will work through tasks one at a time, committing after each, and stop when the PRD is complete or iterations are exhausted.
