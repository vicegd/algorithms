# Changelog

All notable changes to this repository are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

---

## [1.0.8] - 2026-12-25

### Added

- **Advanced data structures:** `AvlTree`, `BTree`, `FenwickTree`, `SegmentTree` and `Trie`.
- **Graphs:** `StrongComponents` (Kosaraju), `MaximumFlow` (Edmonds-Karp) and `BipartiteMatching`.
- **Text and geometry:** New packages `topics.strings` (`KnuthMorrisPratt`, `RabinKarp`) and `topics.geometry` (`ConvexHull`, `ClosestPair`).
- **Large data:** New package `topics.largedata` with `ExternalSort`, `Streams`, `BloomFilter` and `LruCache`.
- **Randomness and approximation:** New packages `topics.randomized` (`Shuffle`, `MillerRabin`) and `topics.approximation` (`LoadBalancing`, `TourFromTree`, `LocalSearch`).
- **Dynamic programming and backtracking:** `MatrixChain`, `HeldKarp`, and `TicTacToe` with minimax and alpha-beta pruning.

## [1.0.7] - 2026-12-25

### Added

- **Quicksort with a three-way partition:** `QuicksortThreeWay`, which is not quadratic when there are many repeated elements.

### Changed

- **Greedy Change:** `calculateCoins` returns `null` when the greedy choices do not manage to pay the amount. Before, it returned an incomplete solution that looked like a complete one.

## [1.0.6] - 2026-12-25

### Added

- **Topological Order:** `TopologicalOrder`, with a queue (Kahn) and with a depth-first search, and cycle detection.
- **Avoiding Repeated Work:** New package `topics.bruteforce.repeatedwork` with prefix sums, two pointers and sliding windows.
- **Activity Selection:** `ActivitySelection`, the greedy algorithm that takes the activity that ends first.
- **Maximum Subarray:** Linear version (Kadane's algorithm) in `MaxSum`, also in its benchmark.

## [1.0.5] - 2026-12-25

### Added

- **Sorting:** Shellsort, Heapsort and Radix Sort are back, together with the new Counting Sort, now that the course goes further than the subject it comes from.
- **Shortest Paths:** `Dijkstra` (greedy) and `BellmanFord` (dynamic programming), next to the existing `FloydWarshall`.

### Changed

- **README:** The topics are no longer numbered, because their numbers did not match the chapters of learnalgorithms.dev.

## [1.0.4] - 2026-12-25

### Added

- **Data Structures:** New package `topics.datastructures` with the structures explained in Part 0 of [learnalgorithms.dev](https://learnalgorithms.dev/concepts/first-steps), written from scratch and with tests: dynamic array, linked list, circular queue, balanced brackets, hash set, binary search tree, min-heap, graph search and union-find, plus a first look at recursion.

## [1.0.3] - 2026-12-05

### Maintenance

- **Dependencies:** JUnit Jupiter 6.1.3, Maven Compiler 3.16.0, Maven Surefire 3.6.1, and SLF4J 2.0.20 (API and reload4j binding updated together); `actions/checkout` v7 and `actions/setup-java` v6. Replaces Dependabot pull requests #8 and #14 to #21.
- **Dependabot:** Grouped related Maven updates (JUnit, SLF4J, Maven plugins) into a single pull request and added GitHub Actions updates.
- **README:** Added CI and Javadoc badges and documented the JaCoCo coverage report generated during `mvn test`.
- **Logging:** Documented in `log4j.properties` that it is read by reload4j through SLF4J (no dependency on Log4j 1.x).

## [1.0.2] - 2026-12-05

### Cleanup and Consistency

- **Course Alignment:** Removed Shellsort, Heapsort, and Radix Sort (no longer part of the course) and the unused `Util.findPosMax`.
- **Javadoc:** Fixed heading levels (`<h2>`/`<h3>` for classes, `<h4>`/`<h5>` for methods) so `javadoc -Xdoclint:all` reports no errors. Rewrote descriptions in plainer English and corrected wrong statements (e.g., the coin change counter-example, the complexity of Maximum Subarray Sum, Quicksort's stack space, the matrix-power Fibonacci method, and backtracking with pruning, which was mislabelled as Branch & Bound).
- **Branch & Bound:** Merged the duplicated `Game` class into `BoardState`, and updated `Heap` to detect repeated states in `O(1)` with a hash set (same behavior as before).
- **Fixes:** `PermutationsTimes` now counts permutations with a `long` (an `int` overflows for n ≥ 13); renamed `StringInterleavingBBTest` to match its file name.
- **README:** Updated the links to [learnalgorithms.dev](https://learnalgorithms.dev) and the lists of implementations.

## [1.0.1] - 2026-11-20

### Java 25, CI, and Documentation

- **Java 25 Upgrade:** Updated Maven compiler source and target to Java 25 and added GitHub Actions CI (`ci.yml`) to verify unit tests and Javadoc generation on every push and pull request.
- **Zero Compiler & Javadoc Warnings:** Resolved all `javac -Xlint:all` warnings (type safety in `Radix`, auxiliary class extraction for `HeuristicType` and `BoardState`, `final` node class in `InterleavingNode`) and cleaned up Javadoc HTML entities and `@see` references across all topics.
- **Dependency & Build Cleanup:** Removed legacy `junit-vintage-engine` and obsolete source exclusions in `pom.xml`, and aligned `README.md` and `CONTRIBUTING.md` with the current repository layout.

## [1.0.0] - 2026-05-17

### Added

- **Sorting Implementations:** Consolidated implementations for Bubble (Standard, Sentinel, Bidirectional), Insertion (Direct, Binary), Selection, Shellsort, Quicksort (Median-of-Three), Mergesort, Heapsort, and Radix Sort (LSD).
- **Parallel Examples:** Added parallel task examples using `ForkJoinPool` and `RecursiveTask`.
- **JUnit Jupiter Tests:** Migrated and expanded the test suite to JUnit Jupiter, replacing manual assertion loops with `assertArrayEquals` and standard assertions.
- **Project Documentation:** Added `SECURITY.md`, `CONTRIBUTING.md`, and `CODE_OF_CONDUCT.md`.
- **Java 21 LTS Upgrade:** Adopted modern Java features such as `var` and Streams where appropriate.
- **SLF4J Guard Clauses:** Guarded trace logs inside tight loops with `log.isTraceEnabled()`.

### Changed

- **Stateless Sorting Classes:** Removed mutable class-level fields (`private int[] elements`) from `Mergesort`, `Heapsort`, and `Radix` so sorting instances are stateless and thread-safe.
- **Dynamic Gap Sequence:** Updated `Shellsort` to compute gap intervals from the array length (`N / 2`) instead of using hardcoded `{7, 3, 1}` values.
- **Naming:** Standardized the use of `key` instead of `pivot` in insertion-based algorithms (`DirectInsertion`, `BinaryInsertion`) to avoid confusion with Quicksort.

### Fixed

- **Mergesort Allocation:** Reused a single pre-allocated auxiliary array across recursive `combine` calls instead of allocating a new array at each step.
- **Binary Search Midpoint:** Replaced `(left + right) / 2` with `left + (right - left) / 2` to prevent integer overflow on large arrays.

## [0.0.1] - 2015-08-24

### Initial Release

- Initial repository creation and first algorithm implementations for the *Algorithmics* course.
