# Report

## 1. Problem Statement
Directed task graph. Compute SCCs and condensation DAG. Produce topological order of components and a derived total order of tasks (respecting component order). On the condensation DAG, compute single-source shortest distances and the longest (critical) path.

## 2. Data
Weight model: edge weights.
Datasets: sample (`data/sample_tasks.json`) and generated sets under `data/small|medium|large` (via `util.DatasetGenerator`).
Each dataset: number of vertices and edges, SCC count, runtime, shortest and longest path results.

## 3. Methods
- **SCC:** Tarjan algorithm, O(n + m)
- **Condensation:** contract SCCs and add edges between components without duplicates
- **Topological sort:** Kahn algorithm, O(n + m)
- **DAG shortest paths:** relaxation along topological order from a given source
- **DAG longest path:** maximum‑DP along topological order (critical path)

## 4. Results

| Dataset         | n  | m   | SCC count | Topo time (ms) | Shortest dist | Shortest path (comp ids) | Longest (critical) dist | Critical path (comp ids) |
|-----------------|----|-----|------------|----------------|----------------|---------------------------|--------------------------|---------------------------|
| sample          | 8  | 7   | 6          | –              | 8              | [5, 4, 3, 2]              | 8                        | [5, 4, 3, 2]              |
| small/graph_1   | 6  | 15  | …          | …              | …              | …                         | …                        | …                         |
| small/graph_2   | 10 | 17  | …          | …              | …              | …                         | …                        | …                         |
| small/graph_3   | 7  | 13  | …          | …              | …              | …                         | …                        | …                         |
| medium/graph_1  | 20 | 107 | …          | …              | …              | …                         | …                        | …                         |
| medium/graph_2  | 16 | 86  | …          | …              | …              | …                         | …                        | …                         |
| medium/graph_3  | 19 | 81  | …          | …              | …              | …                         | …                        | …                         |
| large/graph_1   | 48 | 153 | …          | …              | …              | …                         | …                        | …                         |
| large/graph_2   | 27 | 122 | …          | …              | …              | …                         | …                        | …                         |
| large/graph_3   | 37 | 157 | …          | …              | …              | …                         | …                        | …                         |

## 5. Analysis
- Larger graphs increase SCC + Topo cost linearly.
- DAG shortest is optimal for acyclic tasks versus Dijkstra.
- Condensation drastically reduces complexity when many small cycles merge into few components.

## 6. Conclusions
- SCC + condensation + DAG patterns enable efficient scheduling.
- Critical path equals 8 units (sample). Shortest and longest coincide due to identical weights in sample.
