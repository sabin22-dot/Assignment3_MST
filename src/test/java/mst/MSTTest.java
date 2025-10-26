package mst;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;

public class MSTTest {

    private Graph getSampleConnectedGraph() {
        List<String> nodes = Arrays.asList("A", "B", "C", "D");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 1),
                new Edge("B", "C", 2),
                new Edge("C", "D", 3),
                new Edge("D", "A", 4),
                new Edge("B", "D", 5)
        );
        return new Graph(nodes, edges);
    }

    private Graph getDisconnectedGraph() {
        List<String> nodes = Arrays.asList("A", "B", "C", "X", "Y");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 2),
                new Edge("B", "C", 3)
        );
        return new Graph(nodes, edges);
    }

    private boolean isAcyclic(List<Edge> mst, int nodeCount) {
        Map<String, String> parent = new HashMap<>();
        for (Edge e : mst) {
            String root1 = find(e.from, parent);
            String root2 = find(e.to, parent);
            if (root1.equals(root2)) return false;
            parent.put(root1, root2);
        }
        return mst.size() == nodeCount - 1;
    }

    private String find(String x, Map<String, String> parent) {
        if (!parent.containsKey(x)) return x;
        String root = find(parent.get(x), parent);
        parent.put(x, root);
        return root;
    }

    @Test
    public void testPrimAndKruskalSameCost() {
        Graph g = getSampleConnectedGraph();
        AlgorithmResult prim = Prim.run(g);
        AlgorithmResult kruskal = Kruskal.run(g);
        assertEquals(prim.totalCost, kruskal.totalCost, 0.001);
    }

    @Test
    public void testPrimAcyclicAndConnected() {
        Graph g = getSampleConnectedGraph();
        AlgorithmResult result = Prim.run(g);
        assertTrue(isAcyclic(result.mstEdges, g.nodes.size()));
        assertEquals(g.nodes.size() - 1, result.mstEdges.size());
    }

    @Test
    public void testKruskalAcyclicAndConnected() {
        Graph g = getSampleConnectedGraph();
        AlgorithmResult result = Kruskal.run(g);
        assertTrue(isAcyclic(result.mstEdges, g.nodes.size()));
        assertEquals(g.nodes.size() - 1, result.mstEdges.size());
    }

    @Test
    public void testDisconnectedHandled() {
        Graph g = getDisconnectedGraph();
        AlgorithmResult prim = Prim.run(g);
        AlgorithmResult kruskal = Kruskal.run(g);
        assertFalse(prim.hasMST);
        assertFalse(kruskal.hasMST);
    }

    @Test
    public void testOperationCountsNonNegative() {
        Graph g = getSampleConnectedGraph();
        AlgorithmResult result = Prim.run(g);
        assertTrue(result.operationsCount >= 0);
    }

    @Test
    public void testResultsReproducible() {
        Graph g = getSampleConnectedGraph();
        AlgorithmResult r1 = Kruskal.run(g);
        AlgorithmResult r2 = Kruskal.run(g);
        assertEquals(r1.totalCost, r2.totalCost, 0.001);
    }

    @Test
    public void testExecutionTimeNonNegative() {
        Graph g = getSampleConnectedGraph();
        long start = System.currentTimeMillis();
        AlgorithmResult result = Prim.run(g);
        long end = System.currentTimeMillis();
        long duration = end - start;
        assertTrue("Execution time should be non-negative", duration >= 0);
    }
}
