# Algorithms: An Educational Repository

[![CI](https://github.com/vicegd/algorithms/actions/workflows/ci.yml/badge.svg)](https://github.com/vicegd/algorithms/actions/workflows/ci.yml) [![Javadoc](https://github.com/vicegd/algorithms/actions/workflows/javadoc.yml/badge.svg)](https://vicegd.github.io/algorithms/) ![Java 25](https://img.shields.io/badge/Java-25-blue) ![JUnit 6](https://img.shields.io/badge/JUnit-6-green)

A collection of **algorithm implementations** covering fundamental computer science concepts. This project is designed as an educational resource for students learning algorithmic problem-solving through practical code examples.

**Course:** Algorithmics | **Institution:** [School of Computer Science](https://ingenieriainformatica.uniovi.es/) | [University of Oviedo](http://www.uniovi.es)

---

## 🚀 Quick Start

### Prerequisites
- **Java 25+** (project compiles with Java 25)
- **Maven 3.6+** (tested with 3.9+, uses plugins requiring 3.6+)
- **JUnit 6** (managed automatically by Maven)
- Git (optional)

### Installation, Setup & Testing

The project includes **unit tests** using **JUnit**.

```bash
# Clone the repository
git clone <repository-url>
cd algorithms

# Build the project
mvn clean compile

# Run all tests
mvn test

# Run a specific test class
mvn test -Dtest=YourTestClassName

# Run tests for specific topic
mvn test -Dtest="topics/sorting/**/*Test"

# Tests also write the JaCoCo coverage report to target/site/jacoco/index.html
```

### Project Structure

```
algorithms/
├── src/
│   ├── log4j.properties                # Logging configuration (SLF4J with reload4j)
│   └── topics/                         # Implementations, tests, and benchmarks
│       ├── foundation/                 # Getting started, search, max pairwise product, data structures
│       │   └── structures/             # Java Collections examples (ArrayList, ArrayDeque, LinkedList, Stack, TreeSet…)
│       ├── sorting/                    # Sorting algorithms (Bubble, Insertion, Selection, Quicksort, Mergesort)
│       │   └── utils/                  # Shared sorting utilities & interface
│       ├── divideconquer/              # Divide & Conquer strategies
│       ├── dynamic/                    # Dynamic Programming
│       ├── greedy/                     # Greedy Algorithms
│       │   └── agents/                 # Agent-task assignment & timing helpers
│       ├── backtracking/               # Backtracking techniques
│       ├── branchandbound/             # Branch & Bound methods
│       │   └── utils/                  # Core B&B framework (BranchAndBound, Heap, Node…)
│       │       └── threads/            # Thread-safe B&B variants (BranchAndBoundThreads, HeapThreads, WorkerThread)
│       └── parallel/                   # Parallel algorithms (Fork/Join)
├── docs/                               # GitHub Pages landing page
├── .github/                            # GitHub configuration
│   ├── workflows/                      # CI/CD pipelines
│   │   ├── ci.yml                      # Run tests and verify Javadoc on push/PR
│   │   └── javadoc.yml                 # Publish Javadoc to GitHub Pages
│   ├── ISSUE_TEMPLATE/                 # Issue templates (bug report, feature request, custom)
│   └── dependabot.yml                  # Dependabot version updates (Maven)
├── .editorconfig                       # Editor formatting rules
├── .gitignore                          # Git ignore patterns
├── pom.xml                             # Maven configuration
├── README.md                           # This file
├── CONTRIBUTING.md                     # Contribution guidelines
├── CHANGELOG.md                        # Release history
├── CODE_OF_CONDUCT.md                  # Code of conduct
├── SECURITY.md                         # Security policy
└── LICENSE                             # MIT License
```

---

## 📚 Core Topics & Algorithms

### 1. **Principles of Algorithmics**
**Main implementations:**
- Hello World (the minimal structure of a class)
- Sum of a List
- Maximum of a List
- Factorial (safe and unsafe recursion)
- Maximum Pairwise Product (6 versions, from an overflow bug to a single pass)
- Random Dataset Generator (for the maximum pairwise product)
- Searching (sequential, with sentinel, and binary)
- Java Collections examples (ArrayList, ArrayDeque, HashSet, LinkedHashSet, LinkedList, PriorityQueue, Stack, TreeSet, Vector)

**📖 Learn more:** See [Principles of Algorithmics](https://learnalgorithms.dev/concepts/principles-of-algorithmics)

---

### 2. **Sorting**
**Main implementations:**
- Bidirectional Bubble Sort (Cocktail Shaker Sort)
- Binary Insertion Sort
- Bubble Sort
- Bubble Sort with Sentinel
- Direct Insertion Sort
- Direct Selection Sort
- Mergesort
- Quicksort (Median-of-Three)

**📖 Learn more:** See [Sorting](https://learnalgorithms.dev/concepts/sorting)

---

### 3. **Divide & Conquer**
**Main implementations:**
- Binary Search
- Factorial Calculation
- Fibonacci Sequence
- Greatest Common Divisor
- Majority Element
- Maximum Subarray Sum
- Median Calculation
- Mode Calculation
- Sequential Search
- String Interleaving
- Vector Summation

**📖 Learn more:** See [Divide and Conquer](https://learnalgorithms.dev/concepts/divide-and-conquer)

---

### 4. **Greedy Algorithms**
**Main implementations:**
- 0/1 Knapsack
- Agent-Task Assignment
- Coin Change
- Disk Packing
- Fractional Knapsack
- Knight's Tour
- Knight's Tour (Warnsdorff's Heuristic)
- Multi-Plumber Scheduling
- Rapid Defense Assignment
- Single-Plumber Scheduling
- String Interleaving
- Traveling Salesman (Nearest Neighbor)

**📖 Learn more:** See [Greedy Algorithms](https://learnalgorithms.dev/concepts/greedy-algorithms)

---

### 5. **Dynamic Programming**
**Main implementations:**
- 0/1 Knapsack
- Cheaper Travel on the River
- Coin Change
- Combinations
- Fibonacci Sequence
- Floyd-Warshall (All-Pairs Shortest Path)
- String Interleaving

**📖 Learn more:** See [Dynamic Programming](https://learnalgorithms.dev/concepts/dynamic-programming)

---

### 6. **Backtracking**
**Main implementations:**
- Agent-Task Assignment
- Paths in a Graph (all, simple, shortest and longest; with and without pruning)
- Permutations Generation
- Subset Sum
- Knight's Tour (All Solutions)
- Knight's Tour (First Solution)
- N-Queens (All Solutions)
- N-Queens (First Solution)
- String Interleaving Generator
- Traveling Salesman (with and without pruning)

**📖 Learn more:** See [Backtracking](https://learnalgorithms.dev/concepts/backtracking)

---

### 7. **Branch & Bound**
**Main implementations:**
- Agent-Task Assignment
- The 8-Puzzle
- Optimal Placement of Rectangles
- Optimal Placement of Rectangles (Concurrent Execution)
- String Interleaving Generator

**📖 Learn more:** See [Branch and Bound](https://learnalgorithms.dev/concepts/branch-and-bound)

---

### 8. **Parallel Algorithms**
**Main implementations:**
- Naive Recursive Fibonacci
- Parallel Array Transformation (Fork/Join)
- Parallel Array Squaring (Fork/Join)
- Parallel Array Summation (Fork/Join)
- Parallel Fibonacci (Fork/Join)
- Parallel File Processing (Fork/Join)

**📖 Learn more:** See [Parallel Algorithms](https://learnalgorithms.dev/concepts/parallel-algorithms)

---

## 📖 Additional Resources

- **API Documentation:** [vicegd.github.io/algorithms/javadoc](https://vicegd.github.io/algorithms/javadoc/index.html) — Javadoc for all packages and classes in this repository
- **Learn Algorithms:** [learnalgorithms.dev](https://learnalgorithms.dev) — In-depth explanations of the algorithms and related topics

---

## 📚 Documentation & Resources

To keep the repository organized and secure, our documentation is divided into the following files:

* 📖 **[Contributing Guide](CONTRIBUTING.md):** Coding standards and how to participate.
* 🤝 **[Code of Conduct](CODE_OF_CONDUCT.md):** Guidelines for a healthy and welcoming educational environment.
* 🛡️ **[Security Policy](SECURITY.md):** Possible algorithmic vulnerabilities and how to report them.
* ⏱️ **[Changelog](CHANGELOG.md):** Version history and the evolution of the codebase since 2015.

---

## 👨‍💼 Author

[Vicente García Díaz](http://www.vicentegarciadiaz.com)  
School of Computer Science    
University of Oviedo

---

## 📜 License

MIT License — Copyright (c) 2016 Vicente García Díaz  
See [LICENSE](LICENSE) file for details