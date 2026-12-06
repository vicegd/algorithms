# Contributing to `algorithms`

Contributions are welcome, from typo fixes and clearer Javadocs to new tests or algorithm implementations. Please read these guidelines before opening an issue or pull request.

## Code of Conduct

All contributors are expected to follow the [Code of Conduct](CODE_OF_CONDUCT.md). Keep reviews and discussions respectful and focused on learning.

---

## Ways to Contribute

- **Report issues:** Found a bug, an integer overflow, or an edge-case failure? Open an issue with the expected vs. actual behavior, a minimal reproducer, and your JDK/OS version.
- **Improve documentation:** Fix typos, clarify Javadoc descriptions, or add complexity notes where missing.
- **Add or refine tests:** Add JUnit 6 tests for edge cases (empty arrays, single-element inputs, negative values, boundary conditions).
- **Add new algorithms:** Open an issue first to confirm scope. When useful for teaching, include both a naive version and an optimized version to illustrate the bottleneck.

---

## Development Setup

```bash
# 1. Fork the repository on GitHub and clone your fork
git clone https://github.com/YOUR_USERNAME/algorithms.git
cd algorithms

# 2. Add the original repository as upstream
git remote add upstream https://github.com/vicegd/algorithms.git

# 3. Create a branch for your changes
git checkout -b fix/short-description

# 4. Build and run the test suite
mvn clean test
```

### Branch Naming

Use a short prefix describing the change:

- `feature/short-description` (e.g., `feature/add-dijkstra-greedy`)
- `fix/short-description` (e.g., `fix/integer-overflow-factorial`)
- `docs/short-description` (e.g., `docs/refine-forkjoin-javadoc`)
- `test/short-description` (e.g., `test/add-sorting-edge-cases`)
- `refactor/short-description` (e.g., `refactor/simplify-board-state`)

Before pushing, rebase your branch on top of `upstream/master` to keep history linear:

```bash
git fetch upstream
git rebase upstream/master
```

---

## Coding Standards

### Formatting and Style

- **Indentation:** 4 spaces per level (no tabs), as configured in `.editorconfig`.
- **Line length:** 120 characters maximum.
- **Braces:** K&R style (opening brace on the same line).
- **Naming:** `PascalCase` for classes/interfaces, `camelCase` for methods/variables, `UPPER_CASE_WITH_UNDERSCORES` for constants.

### Modern Java

- Target **Java 25**.
- Use `var` when the concrete type is obvious from the right-hand side.
- Prefer modern standard APIs (`List.of()`, `Instant`, `Duration`, Streams) over legacy alternatives when they improve readability.

### Input Validation

Check for `null` inputs, empty structures, or invalid bounds at public entry points and throw descriptive runtime exceptions (e.g., `IllegalArgumentException`) rather than failing silently.

---

## Testing Requirements

All unit tests use **JUnit Jupiter (JUnit 6)**.

- **Heavy fixtures:** If a test allocates large arrays or a `ForkJoinPool`, initialize them once in `@BeforeAll` and clean them up in `@AfterAll` instead of `@BeforeEach`.
- **Logging:** Avoid logging inside large loops; guard trace messages with `log.isTraceEnabled()`.
- **Preconditions vs. validation:** Do not add tests that require an algorithm to verify an expensive precondition. For example, binary search assumes its input is already sorted; checking sortedness would cost `O(N)` and defeat its `O(log N)` complexity.

---

## Javadoc Standards

Public classes and methods should include valid Javadoc using standard HTML tags so `mvn javadoc:javadoc` succeeds without warnings:

| Purpose | Tag |
| --- | --- |
| Paragraphs | `<p>` |
| Class headings | `<h2>`, `<h3>` |
| Method headings | `<h4>`, `<h5>` |
| Lists | `<ul>`, `<ol>`, `<li>` |
| Code / complexity | `<code>` or `{@code ...}` |
| Emphasis | `<strong>` |

```java
/**
 * <h4>Recursive Factorial</h4>
 * <p>
 * Computes the factorial of a non-negative integer recursively.
 * </p>
 * <ul>
 *   <li><strong>Time Complexity:</strong> <code>O(N)</code> — N recursive calls.</li>
 *   <li><strong>Space Complexity:</strong> <code>O(N)</code> — N stack frames.</li>
 * </ul>
 *
 * @param n the number whose factorial is computed
 * @return the factorial of {@code n}
 */
```

---

## Pull Requests and Commit Messages

Before opening a pull request:

1. Run `mvn clean test` and make sure all tests pass.
2. Run `mvn javadoc:javadoc` and verify there are no Javadoc errors or warnings.
3. Rebase onto the latest `upstream/master`.

Use conventional commit messages when possible:

```text
<type>(<scope>): <short description>
```

Common types: `feat`, `fix`, `docs`, `test`, `refactor`, `perf`, `build`.

Examples:

```text
feat(parallel): add ForkJoin recursive task for array sum
fix(factorial): avoid integer overflow using BigInteger
docs(sorting): clarify Quicksort space complexity in Javadoc
```
