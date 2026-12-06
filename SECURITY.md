# Security & Reliability Policy

This is an educational repository of algorithm implementations. It is not a production library and does not handle network requests, authentication, or sensitive user data, so a private disclosure process is not required.

## What Counts as a Reliability Issue

In the context of this repository, critical issues include:

- **Arithmetic overflows:** Operations exceeding 32-bit or 64-bit bounds.
- **Resource exhaustion:** Infinite loops, memory leaks, or unintended stack overflows.
- **Concurrency bugs:** Deadlocks or race conditions in parallel implementations.

## Reporting an Issue

Open a standard [GitHub Issue](https://github.com/vicegd/algorithms/issues):

1. Describe the flaw and the affected class or method.
2. Include a minimal code snippet or input dataset that reproduces the problem.
3. If you already have a fix, feel free to open a pull request referencing the issue.
