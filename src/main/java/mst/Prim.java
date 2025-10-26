package mst;

import java.util.*;

public class Prim {
    public static AlgorithmResult run(Graph g) {
        long ops = 0L;
        long start = System.nanoTime();

        if (g.vertexCount() == 0) return AlgorithmResult.noMST();
        Map<String, List<Edge>> adj = g.adjacency();
        Set<String> visited = new HashSet<>();
        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;

        // Start from first node
        String startNode = g.nodes.get(0);
        visited.add(startNode);

        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        // push edges from start
        for (Edge e : adj.get(startNode)) {
            pq.add(e); ops++;
        }

        while (!pq.isEmpty() && visited.size() < g.vertexCount()) {
            Edge e = pq.poll(); ops++;
            if (visited.contains(e.to)) {
                continue;
            }
            // add edge to MST
            mst.add(new Edge(e.from, e.to, e.weight));
            totalCost += e.weight;
            visited.add(e.to);

            // push new edges from the newly visited node
            for (Edge ne : adj.get(e.to)) {
                if (!visited.contains(ne.to)) {
                    pq.add(ne); ops++;
                }
            }
        }

        long end = System.nanoTime();
        AlgorithmResult res = new AlgorithmResult();
        res.operationsCount = ops;
        res.executionTimeMs = (end - start) / 1_000_000.0;
        res.mstEdges = mst;
        res.totalCost = totalCost;
        res.hasMST = (visited.size() == g.vertexCount());
        if (!res.hasMST) {
            // if not all vertices visited, no MST for disconnected graph
            return AlgorithmResult.noMST();
        }
        return res;
    }
}
