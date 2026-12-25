# Algorithms

[![CI](https://github.com/vicegd/algorithms/actions/workflows/ci.yml/badge.svg)](https://github.com/vicegd/algorithms/actions/workflows/ci.yml) [![Javadoc](https://github.com/vicegd/algorithms/actions/workflows/javadoc.yml/badge.svg)](https://vicegd.github.io/algorithms/) ![Java 25](https://img.shields.io/badge/Java-25-blue) ![JUnit 6](https://img.shields.io/badge/JUnit-6-green)

Java implementations, unit tests, and timing benchmarks for the *Algorithmics* course at the [School of Computer Science](https://ingenieriainformatica.uniovi.es/), [University of Oviedo](https://www.uniovi.es).

Companion theory website: [learnalgorithms.dev](https://learnalgorithms.dev)  
API documentation: [vicegd.github.io/algorithms/javadoc](https://vicegd.github.io/algorithms/javadoc/index.html)

---

## Getting Started

### Prerequisites

- **Java 25+**
- **Maven 3.6+** (tested with 3.9+)
- **JUnit 6** (managed by Maven)
- **Git** (optional)

### Build and Test

```bash
# Clone the repository
git clone https://github.com/vicegd/algorithms.git
cd algorithms

# Compile the project
mvn clean compile

# Run all tests (also generates the JaCoCo report at target/site/jacoco/index.html)
mvn test

# Run a specific test class
mvn test -Dtest=YourTestClassName

# Run all tests for a specific topic
mvn test -Dtest="topics/sorting/**/*Test"
```

### Project Structure

```text
algorithms/
├── src/
│   ├── log4j.properties                # Logging configuration (SLF4J with reload4j)
│   └── topics/                         # Implementations, tests, and benchmarks
│       ├── foundation/                 # Getting started, search, max pairwise product, data structures
│       │   └── structures/             # Java Collections examples (ArrayList, ArrayDeque, LinkedList, Stack, TreeSet…)
│       ├── datastructures/             # Data structures and recursion from scratch (list, queue, hash set, tree, heap, graph, topological order, union-find), and advanced ones (AVL, B-tree, Fenwick, segment tree, trie, strong components, maximum flow)
│       ├── sorting/                    # Sorting algorithms (Bubble, Insertion, Selection, Shellsort, Quicksort, Mergesort, Heapsort, Counting, Radix)
│       │   └── utils/                  # Shared sorting utilities & interface
│       ├── bruteforce/                 # Avoiding repeated work (prefix sums, two pointers, sliding windows)
│       ├── divideconquer/              # Divide & Conquer strategies
│       ├── dynamic/                    # Dynamic Programming
│       ├── greedy/                     # Greedy Algorithms
│       │   └── agents/                 # Agent-task assignment & timing helpers
│       ├── backtracking/               # Backtracking techniques
│       ├── branchandbound/             # Branch & Bound methods
│       │   └── utils/                  # Core B&B framework (BranchAndBound, Heap, Node…)
│       │       └── threads/            # Thread-safe B&B variants (BranchAndBoundThreads, HeapThreads, WorkerThread)
│       ├── parallel/                   # Parallel algorithms (Fork/Join)
│       ├── largedata/                  # External sorting, data streams, Bloom filter, LRU cache
│       ├── strings/                    # Searching in text (Knuth-Morris-Pratt, Rabin-Karp)
│       ├── geometry/                   # Convex hull and closest pair of points
│       ├── randomized/                 # Shuffle and Miller-Rabin
│       └── approximation/              # Sharing work, traveling salesman from the tree, local search
├── docs/                               # GitHub Pages landing page
├── .github/
│   ├── workflows/
│   │   ├── ci.yml                      # Run tests and verify Javadoc on push/PR
│   │   └── javadoc.yml                 # Publish Javadoc to GitHub Pages
│   ├── ISSUE_TEMPLATE/                 # Issue templates (bug report, feature request, custom)
│   └── dependabot.yml                  # Dependabot updates (Maven and GitHub Actions)
├── .editorconfig                       # Editor formatting rules
├── .gitignore
├── pom.xml                             # Maven configuration
├── README.md
├── CONTRIBUTING.md
├── CHANGELOG.md
├── CODE_OF_CONDUCT.md
├── SECURITY.md
└── LICENSE
```

---

## Topics and Implementations

### Data Structures and Recursion

- Balanced Brackets (with a stack)
- Binary Search Tree
- Circular Queue
- Dynamic Array (with amortized growth)
- Graph Search (breadth-first, depth-first, and connected components)
- Hash Set (with chaining)
- Linked List
- Min-Heap (priority queue)
- Recursion (factorial, order of the calls, and climbing stairs)
- Topological Order (Kahn and depth-first, with cycle detection)
- Union-Find (disjoint sets)

Theory: [First Steps](https://learnalgorithms.dev/concepts/first-steps) and [Trees and Graphs](https://learnalgorithms.dev/concepts/trees-and-graphs)

### Advanced Data Structures

- AVL Tree
- B-Tree
- Fenwick Tree
- Segment Tree
- Trie

Theory: [Advanced Data Structures](https://learnalgorithms.dev/concepts/advanced-data-structures)

### Graphs, Text and Geometry

- Bipartite Matching
- Closest Pair of Points
- Convex Hull (Andrew)
- Knuth-Morris-Pratt
- Maximum Flow (Edmonds-Karp)
- Rabin-Karp
- Strongly Connected Components (Kosaraju)

Theory: [Graphs, Text and Geometry](https://learnalgorithms.dev/concepts/graphs-text-and-geometry)

### Large Data and Online Decisions

- Bloom Filter
- External Sorting (merge of sorted runs)
- Frequent Elements (Misra-Gries)
- LRU Cache
- Reservoir Sampling

Theory: [Large Data and Online Decisions](https://learnalgorithms.dev/concepts/large-data-and-online-decisions)

### Randomness and Approximation

- Fisher-Yates Shuffle
- Local Search for the Traveling Salesman (2-opt and simulated annealing)
- Miller-Rabin (primality)
- Sharing Work among Machines
- Traveling Salesman from the Spanning Tree

Theory: [Randomness and Approximation](https://learnalgorithms.dev/concepts/randomness-and-approximation)

### Principles of Algorithmics

- Hello World (minimal class structure)
- Sum of a List
- Maximum of a List
- Factorial (safe and unsafe recursion)
- Maximum Pairwise Product (6 versions, from an overflow bug to a single pass)
- Random Dataset Generator (for the maximum pairwise product)
- Searching (sequential, with sentinel, and binary)
- Java Collections examples (`ArrayList`, `ArrayDeque`, `HashSet`, `LinkedHashSet`, `LinkedList`, `PriorityQueue`, `Stack`, `TreeSet`, `Vector`)

Theory: [Principles of Algorithmics](https://learnalgorithms.dev/concepts/principles-of-algorithmics)

### Sorting

- Bidirectional Bubble Sort (Cocktail Shaker Sort)
- Binary Insertion Sort
- Bubble Sort
- Bubble Sort with Sentinel
- Counting Sort
- Direct Insertion Sort
- Direct Selection Sort
- Heapsort
- Mergesort
- Quicksort (Median-of-Three, and with a three-way partition)
- Radix Sort (LSD - Least Significant Digit)
- Shellsort

Theory: [Sorting](https://learnalgorithms.dev/concepts/sorting)

### Brute Force

- Prefix Sums
- Sliding Window (fixed and variable size)
- Two Pointers (pair with a given sum)

Theory: [Brute Force](https://learnalgorithms.dev/concepts/brute-force)

### Divide and Conquer

- Binary Search
- Factorial Calculation
- Fibonacci Sequence
- Greatest Common Divisor
- Majority Element
- Maximum Subarray Sum (from cubic to linear)
- Median Calculation
- Mode Calculation
- Sequential Search
- String Interleaving
- Vector Summation

Theory: [Divide and Conquer](https://learnalgorithms.dev/concepts/divide-and-conquer)

### Greedy Algorithms

- 0/1 Knapsack
- Activity Selection
- Agent-Task Assignment
- Coin Change
- Dijkstra (Shortest Paths)
- Disk Packing
- Fractional Knapsack
- Knight's Tour
- Knight's Tour (Warnsdorff's Heuristic)
- Multi-Plumber Scheduling
- Rapid Defense Assignment
- Single-Plumber Scheduling
- String Interleaving
- Traveling Salesman (Nearest Neighbor)

Theory: [Greedy Algorithms](https://learnalgorithms.dev/concepts/greedy-algorithms)

### Dynamic Programming

- 0/1 Knapsack
- Bellman-Ford (Shortest Paths with Negative Weights)
- Cheaper Travel on the River
- Coin Change
- Combinations
- Fibonacci Sequence
- Floyd-Warshall (All-Pairs Shortest Path)
- Matrix Chain Multiplication
- String Interleaving
- Traveling Salesman with Subsets (Held-Karp)

Theory: [Dynamic Programming](https://learnalgorithms.dev/concepts/dynamic-programming)

### Backtracking

- Agent-Task Assignment
- Knight's Tour (All Solutions)
- Knight's Tour (First Solution)
- N-Queens (All Solutions)
- N-Queens (First Solution)
- Paths in a Graph (all, simple, shortest, and longest; with and without pruning)
- Permutations Generation
- String Interleaving Generator
- Subset Sum
- Tic-tac-toe (minimax and alpha-beta pruning)
- Traveling Salesman (with and without pruning)

Theory: [Backtracking](https://learnalgorithms.dev/concepts/backtracking)

### Branch and Bound

- Agent-Task Assignment
- The 8-Puzzle
- Optimal Placement of Rectangles
- Optimal Placement of Rectangles (Concurrent Execution)
- String Interleaving Generator

Theory: [Branch and Bound](https://learnalgorithms.dev/concepts/branch-and-bound)

### Parallel Algorithms

- Naive Recursive Fibonacci
- Parallel Array Transformation (Fork/Join)
- Parallel Array Squaring (Fork/Join)
- Parallel Array Summation (Fork/Join)
- Parallel Fibonacci (Fork/Join)
- Parallel File Processing (Fork/Join)

Theory: [Parallel Algorithms](https://learnalgorithms.dev/concepts/parallel-algorithms)

---

## Documentation

- [Contributing Guide](CONTRIBUTING.md) — coding standards, testing, and pull request workflow.
- [Code of Conduct](CODE_OF_CONDUCT.md) — guidelines for discussions and contributions.
- [Security & Reliability Policy](SECURITY.md) — how to report bugs, overflows, or concurrency issues.
- [Changelog](CHANGELOG.md) — release history since 2015.

---

## Author

[Vicente García Díaz](https://www.vicentegarciadiaz.com)  
School of Computer Science, University of Oviedo

---

## How to Cite

If you use this repository in your work, please cite it (GitHub also offers the citation through the **Cite this repository** button, from [CITATION.cff](CITATION.cff)):

> García-Díaz, V. (2015). *Algorithms: Java implementations for the Algorithmics course* [Computer software]. https://github.com/vicegd/algorithms

```bibtex
@software{Garcia-Diaz_Algorithms_Java_implementations_2015,
author = {García-Díaz, Vicente},
license = {MIT},
month = aug,
title = {{Algorithms: Java implementations for the Algorithmics course}},
url = {https://github.com/vicegd/algorithms},
year = {2015}
}
```

---

## License

MIT License — Copyright (c) 2015 Vicente García Díaz  
See [LICENSE](LICENSE) for details.
