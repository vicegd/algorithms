# Changelog

All notable changes to the repository will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

---

## [1.0.3] - 2026-12-05
### 🔧 Maintenance
* **Dependencies:** JUnit Jupiter 6.1.3, Maven Compiler 3.16.0, Maven Surefire 3.6.1 and SLF4J 2.0.20 (API and reload4j binding updated together); `actions/checkout` v7 and `actions/setup-java` v6. Replaces Dependabot pull requests #8 and #14 to #21.
* **Dependabot:** Related updates (JUnit, SLF4J, Maven plugins) are grouped into a single pull request, and GitHub Actions are now updated too.
* **README:** CI and Javadoc badges; JaCoCo already writes the coverage report during `mvn test`.
* **Logging:** `log4j.properties` documents that it is read by reload4j through SLF4J (no dependency on Log4j 1.x).

## [1.0.2] - 2026-12-05
### 🧹 Cleanup and Consistency
* **Course Alignment:** Removed Shellsort, Heapsort and Radix Sort (no longer part of the course) and the unused `Util.findPosMax`.
* **Javadoc:** Heading levels are now valid (`<h2>`/`<h3>` for classes, `<h4>`/`<h5>` for methods), so `javadoc -Xdoclint:all` reports no errors. Rewrote descriptions in plainer English and corrected wrong statements (e.g., the coin change counter-example, the complexity of Maximum Subarray Sum, Quicksort's stack space, the matrix-power Fibonacci method, and backtracking with pruning, which was mislabelled as Branch & Bound).
* **Branch & Bound:** Merged the duplicated `Game` class into `BoardState`, and made `Heap` detect repeated states in `O(1)` with a hash set (same behavior as before).
* **Fixes:** `PermutationsTimes` now counts permutations with a `long` (an `int` overflows for n ≥ 13); renamed `StringInterleavingBBTest` to match its file name.
* **README:** Updated the links to [learnalgorithms.dev](https://learnalgorithms.dev) and the lists of implementations.

---

## [1.0.1] - 2026-11-20
### 🔧 Java 25, CI & Documentation Polish
* **Java 25 Upgrade:** Updated Maven compiler source and target to Java 25 and added GitHub Actions CI (`ci.yml`) to verify unit tests and Javadoc generation on every push and pull request.
* **Zero Compiler & Javadoc Warnings:** Resolved all `javac -Xlint:all` warnings (type safety in `Radix`, auxiliary class extraction for `HeuristicType` and `BoardState`, `final` node class in `InterleavingNode`) and cleaned up Javadoc HTML entities and `@see` references across all topics.
* **Dependency & Build Cleanup:** Removed legacy `junit-vintage-engine` and obsolete source exclusions in `pom.xml`, and aligned `README.md` and `CONTRIBUTING.md` with the current repository layout.

---

## [1.0.0] - 2026-05-17
### 🚀 Stable Release & Major Refactoring
This release establishes a fully modernized, thread-safe, and robust academic framework for algorithm engineering, consolidating all architectural improvements from 2015 to the present.

### 🆕 Added
* **Core Sorting Arsenal:** Established and refined foundational implementations for Bubble (Standard, Sentinel, Bidirectional), Insertion (Direct, Binary), Selection, Shellsort, Quicksort (Median-of-Three), Mergesort, Heapsort, and Radix Sort (LSD).
* **Parallel Foundations:** Integrated advanced parallel task processing examples using `ForkJoinPool` and `RecursiveTask`.
* **JUnit 5 Jupiter Integration:** Fully migrated and expanded the validation suite, replacing manual loops with advanced native assertions like `assertArrayEquals`.
* **Standardized Knowledge Infrastructure:** Added comprehensive `SECURITY.md`, `CONTRIBUTING.md`, and a student-focused `CODE_OF_CONDUCT.md`.
* **Java 21 LTS Upgrade:** Adopted modern language features including local variable type inference (`var`) and enhanced stream pipelines.
* **SLF4J Guard Clauses:** Wrapped all intensive execution traces with `log.isTraceEnabled()` checkpoints to prevent CPU bottlenecks when tracing is inactive.

### 🔄 Changed
* **Stateless Architecture:** Completely re-engineered `Mergesort`, `Heapsort`, and `Radix` to remove class-level state mutable fields (`private int[] elements`). All operations are now thread-safe and safe for concurrent execution.
* **Dynamic Gap Sequence:** Upgraded `Shellsort` to dynamically compute gap intervals based on array length (`N/2`), removing legacy hardcoded `{7, 3, 1}` constraints.
* **Nomenclature Refinement:** Standardized the use of `key` instead of `pivot` across all insertion-based algorithms (`DirectInsertion`, `BinaryInsertion`) to reinforce conceptual boundaries before students learn Quicksort.

### 🐛 Fixed
* **Mergesort Memory Allocation:** Eliminated the garbage collection bottleneck in the recursive `combine` step by utilizing a single, pre-allocated auxiliary space array.
* **Binary Search Integer Overflow:** Replaced the legacy midpoint calculation `(left + right) / 2` with `left + (right - left) / 2` to prevent negative arithmetic overflow on massive datasets.

---

## [0.0.1] - 2015-08-24
### 🌱 Project Inception
* Initial repository creation and first algorithmic commits for the university foundations course.