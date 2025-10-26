# MST Algorithm Report – Assignment 3

This Java project focuses on optimizing a **city transportation network** using **Minimum Spanning Tree (MST)** algorithms:
- Prim’s Algorithm  
- Kruskal’s Algorithm  

Both algorithms are implemented in Java and compared in terms of **execution time**, **operation count**, and **efficiency**.

---

## 📁 Project Structure
Assignment3_daa/
├── data/
│ ├── ass_3_input.json
│ ├── ass_3_output.json
│ └── results_summary.csv
├── docs/
│ ├── Assignment 3 reportdaa.docx
│ ├── img.png
│ ├── performance_chart.png
│ ├── operation_chart.png
│ ├── scaling_chart.png
│ └── complexity_chart.png
├── src/
│ ├── main/java/mst/
│ └── test/java/mst/
├── pom.xml
└── README.md

---

## ⚙️ How to Run
### Requirements
- Java 11 or higher  
- Apache Maven installed  

### Run the project
```bash
mvn compile exec:java -Dexec.mainClass="mst.Main"
Run unit tests
mvn test
📊 Output Files
Folder	File	Description
data/	ass_3_input.json	Input graph data
results/	ass_3_output.json	MST computation results
results/	results_summary.csv	Performance summary (cost, time, operations)
docs/	.docx and .png	Analytical report and graphs
🧠 Summary of Results
Graph ID	Vertices	Edges	Prim Cost	Kruskal Cost	Prim Time (ms)	Kruskal Time (ms)
1	6	8	40	40	1.126	0.245
2	8	11	70	70	0.026	0.017
3	10	15	73	73	0.064	0.025
4	12	18	70	70	0.031	0.024
5	20	31	168	168	0.103	0.102
🧩 Comparison (Prim vs Kruskal)
Feature	Prim’s Algorithm	Kruskal’s Algorithm
Approach	Vertex-based	Edge-based
Data Structure	Priority Queue	Union–Find
Graph Representation	Adjacency Matrix / List	Edge List
Cycle Management	Grows connected component	Uses Union–Find
Complexity	O(V²) or O(E log V)	O(E log E)
Suitable for	Dense Graphs	Sparse Graphs
🏁 Conclusions
Both algorithms yield the same total MST cost.
Kruskal’s Algorithm performs slightly faster on sparse graphs.
Prim’s Algorithm performs better on dense graphs.
Implementation verified by JUnit tests for correctness, performance, and reproducibility.
📚 References
W3Schools – Prim’s Algorithm
GeeksForGeeks – Difference between Prim’s and Kruskal’s
🧾 Author
Sabina Zhumagalieva
Group: SE-2422
Astana IT University, 2025
e trackingUtils.java – helper methods for timing, formatting, and performance tracking

