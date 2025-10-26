package mst;

import java.util.*;

public class Kruskal {
    static class DSU {
        Map<String, String> parent = new HashMap<>();
        Map<String, Integer> rank = new HashMap<>();
        long ops = 0L;

        DSU(Collection<String> nodes) {
            for (String n : nodes) {
                parent.put(n, n);
                rank.put(n, 0);
            }
        }
        String find(String x) {
            ops++;
            if (!parent.get(x).equals(x)) {
                parent.put(x, find(parent.get(x)));
            }
            return parent.get(x);
        }
        boolean union(String a, String b) {
            String ra = find(a);
            String rb = find(b);
            if (ra.equals(rb)) return false;
            int rka = rank.get(ra), rkb = rank.get(rb);
            if (rka < rkb) {
                parent.put(ra, rb);
            } else if (rka > rkb) {
                parent.put(rb, ra);
            } else {
                parent.put(rb, ra);
                rank.put(ra, rka + 1);
            }
            ops++;
            return true;
        }
    }

    public static AlgorithmResult run(Graph g) {
        long start = System.nanoTime();
        long ops = 0L;

        List<Edge> edges = new ArrayList<>(g.edges);
        // Sort edges by weight (we can't measure internal comparisons, so we count processed edges & unions)
        edges.sort(Comparator.comparingInt(e -> e.weight));

        DSU dsu = new DSU(g.nodes);
        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;

        for (Edge e : edges) {
            ops++;
            if (dsu.union(e.from, e.to)) {
                mst.add(e);
                totalCost += e.weight;
                if (mst.size() == g.vertexCount() - 1) break;
            }
        }
        ops += dsu.ops;

        boolean hasMST = (mst.size() == Math.max(0, g.vertexCount() - 1));
        long end = System.nanoTime();

        AlgorithmResult res = new AlgorithmResult();
        res.operationsCount = ops;
        res.executionTimeMs = (end - start) / 1_000_000.0;
        res.mstEdges = mst;
        res.totalCost = totalCost;
        res.hasMST = hasMST;
        if (!hasMST) {
            return AlgorithmResult.noMST();
        }
        return res;
    }
}
