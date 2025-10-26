package mst;

import java.util.*;

public class AlgorithmResult {
    public List<Edge> mstEdges = new ArrayList<>();
    public int totalCost = 0;
    public long operationsCount = 0L;
    public double executionTimeMs = 0.0;
    public boolean hasMST = true;

    public AlgorithmResult() { }

    public static AlgorithmResult noMST() {
        AlgorithmResult r = new AlgorithmResult();
        r.hasMST = false;
        r.mstEdges = Collections.emptyList();
        r.totalCost = 0;
        r.operationsCount = 0;
        r.executionTimeMs = 0.0;
        return r;
    }
}
