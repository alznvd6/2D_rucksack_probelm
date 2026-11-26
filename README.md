# 2D Knapsack Problem

A Java implementation and benchmark of the **2D (two-dimensional) knapsack problem**, created as a university project for an **Algorithm Design** course.

The project compares dynamic programming, backtracking, branch-and-bound, and greedy approaches on instances with both weight and volume constraints.

![Execution Time Comparison](report/execution_time_chart.png)

## Problem Statement

Given a set of items, each with a profit, weight, and volume, choose a subset that maximizes total profit while staying within both the weight and volume capacities.

## Implemented Algorithms

| Algorithm | Class | Approach |
|---|---|---|
| Dynamic Programming | `DPSolver.java` | Exact optimization |
| Backtracking | `BacktrackingSolver.java` | Exhaustive search |
| Branch and Bound | `SimpleBranchAndBound.java` | Search with pruning |
| Greedy | `GreedySolver.java` | Heuristic; may not find the optimum |

The greedy solver ranks items by profit divided by the sum of their weight and volume, then adds an item if it fits within both remaining capacities.

## Project Structure

```text
.
├── src/
│   ├── Item.java
│   ├── DPSolver.java
│   ├── BacktrackingSolver.java
│   ├── SimpleBranchAndBound.java
│   ├── GreedySolver.java
│   ├── DataGenerator.java
│   ├── Demo.java
│   └── Test.java
├── test_data/
│   └── input_<size>_inst<instance>.txt
└── report/
    ├── results.csv
    ├── graph.py
    └── execution_time_chart.png
```

## Requirements

- Java Development Kit (JDK) 8 or newer
- Python 3 and the `pandas` and `matplotlib` packages to generate the chart

Install the Python dependencies with:

```bash
pip install pandas matplotlib
```

## Getting Started

Clone the repository and compile the Java files from the repository root:

```bash
git clone https://github.com/alznvd6/2D_rucksack_probelm.git
cd 2D_rucksack_probelm
javac src/*.java
```

Run the demo, which compares the solvers on several small examples:

```bash
java -cp src Demo
```

## Generating Test Data

The repository includes test input files. To generate new randomized instances, run:

```bash
java -cp src DataGenerator
```

The generator creates three instances for each item count: 5, 10, 20, 30, 40, 50, 70, and 100. Capacities are based on approximately half of the total generated weight and volume.

Each input file starts with the item count, maximum weight, and maximum volume, followed by one item per line:

```text
<number of items> <maximum weight> <maximum volume>
<profit> <weight> <volume>
...
```

## Running the Benchmark

Run the benchmark from the repository root:

```bash
java -cp src Test
```

It reads the input files in `test_data/`, measures solver execution times, prints a summary, and writes average timings to `report/results.csv`. The benchmark limits some algorithms to smaller inputs because their running time can grow quickly.

## Generating the Chart

After running the benchmark, create the execution-time chart with:

```bash
python report/graph.py
```

The script reads `report/results.csv` and saves the chart to `report/execution_time_chart.png`. It uses a logarithmic scale for execution time.

## Complexity Notes

Let `n` be the number of items, and let `W` and `V` be the weight and volume capacities.

| Algorithm | Complexity (high-level) |
|---|---|
| Dynamic Programming | `O(n × W × V)` time and space in this implementation |
| Backtracking | `O(2ⁿ)` worst-case time |
| Branch and Bound | `O(2ⁿ)` worst-case time; pruning can reduce work on some instances |
| Greedy | `O(n log n)` time, primarily due to sorting |

Actual performance depends on the input instance and machine. The benchmark results are intended for comparison, not as universal timings.

## Course Project

This project was developed for a university **Algorithm Design** course as an exercise in implementing and comparing optimization strategies for a two-constraint knapsack problem.
