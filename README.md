# Smart City / Smart Campus Scheduling (Java)

This project implements:
- Strongly Connected Components (Tarjan) and condensation DAG.
- Topological sort (Kahn) of the condensation.
- Single-source shortest paths on DAG via topo order.
- Longest (critical) path on DAG via max-DP along topo order.
- Dataset generator for small/medium/large graphs under `data/`.
- JUnit 5 tests.

## Build & Run

Requirements: Java 17+, Maven.

```bash
mvn -q clean test
mvn -q exec:java -Dexec.args="data/sample_tasks.json"
mvn -q exec:java -Dexec.mainClass=util.DatasetGenerator
```

## Inputs
JSON with fields: `directed`, `n`, `edges[{u,v,w}]`, `source`, `weight_model` (edge). Place files under `data/`.

## Outputs (Main)
- SCC count and component listing.
- Condensation DAG stats (nodes, edges).
- Topological order of components, and derived order of original tasks.
- Shortest distances from the source component and reconstruction of one optimal path.
- Longest distance (critical length) and reconstruction of one critical path.

## Project Layout
```
src/main/java/graph/common    Graph and metrics interface
src/main/java/graph/scc       Tarjan SCC + condensation
src/main/java/graph/topo      Kahn topological sort
src/main/java/graph/dagsp     DAG shortest/longest paths
src/main/java/util            GraphIO, DatasetGenerator, Main
src/test/java/graph           JUnit tests
data/                         Sample + generated datasets
REPORT.md                     Analysis template
```

## Grading Mapping
- Algorithmic correctness (SCC + Condensation + Topo + DAG-SP): implemented and covered by tests.
- Report & analysis: see `REPORT.md` template committed in repo.
- Code quality & tests: modular packages, readable classes, JUnit tests, deterministic sample.
- Repo/Git hygiene: README with clear instructions and structure; build is reproducible via Maven.
