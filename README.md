Assignment 3 – Optimization of a City Transportation Network (MST)
This Java project optimizes a city’s transportation network using Minimum Spanning Tree (MST) algorithms:
Prim’s Algorithm
Kruskal’s Algorithm
The goal is to minimize the total cost of roads connecting all districts.
Project Structure
Assignment3_daa/
├── src/
│   ├── main/java/mst/
│   │   ├── Graph.java
│   │   ├── Edge.java
│   │   ├── Prim.java
│   │   ├── Kruskal.java
│   │   ├── AlgorithmResult.java
│   │   ├── CsvWriter.java
│   │   ├── Utils.java
│   │   └── Main.java
│   └── test/java/mst/
│       └── MSTTest.java
├── data/
│   ├── ass_3_input.json
│   └── ass_3_output.json
├── results/
│   └── result_summary.csv
├── docs/
│   └── report.md
├── pom.xml
How to Run
Requirements
Java 11 or higher
Apache Maven installed
Steps
cd Assignment3_daa
mvn compile exec:java -Dexec.mainClass="mst.Main"
Output Files
File Description
data/ass_3_output.json Detailed MST results (edges, cost, operations)
results/result_summary.csv Performance summary for each dataset
Testing
To run automated tests:
mvn test
Includes:
MST total cost comparison (Prim vs Kruskal)
Edge count validation (E = V - 1)
Cycle detection
Handling of disconnected graphs
Non-negative execution time
Reproducibility check
Input Format
{
  "graphs": [
    {
      "id": 1,
      "nodes": ["A", "B", "C", "D"],
      "edges": [
        {"from": "A", "to": "B", "weight": 5},
        {"from": "B", "to": "C", "weight": 3},
        {"from": "C", "to": "D", "weight": 2}
      ]
    }
  ]
}
Output Format
{
  "results": [
    {
      "graph_id": 1,
      "input_stats": { "vertices": 4, "edges": 3 },
      "prim": {
        "mst_edges": [...],
        "total_cost": 10,
        "operations_count": 24,
        "execution_time_ms": 0.54
      },
      "kruskal": {
        "mst_edges": [...],
        "total_cost": 10,
        "operations_count": 19,
        "execution_time_ms": 0.31
      }
    }
  ]
}
Algorithms Used
Algorithm Description Best for
Prim’s Algorithm Expands MST from a starting vertex using a priority queue Dense graphs
Kruskal’s Algorithm Sorts all edges and adds them while avoiding cycles (Union–Find) Sparse graphs
Performance Summary Example
Graph ID Vertices Edges Prim Cost Kruskal Cost Prim Time (ms) Kruskal Time (ms)
1 6 8 40 40 1.126 0.245
2 8 11 70 70 0.026 0.017
3 10 15 73 73 0.064 0.025
Additional Features
CsvWriter.java – exports performance data to CSV
Utils.java – helper methods for timing, formatting, and performance trackingUtils.java – helper methods for timing, formatting, and performance tracking

