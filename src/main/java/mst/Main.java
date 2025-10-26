package mst;

import java.io.IOException;
import java.util.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws IOException {
        String inputPath = Paths.get("data", "ass_3_input.json").toString();
        String outputPath = Paths.get("data", "ass_3_output.json").toString();
        String csvPath = Paths.get("data", "results_summary.csv").toString();

        List<Graph> graphs = Utils.readGraphs(inputPath);

        List<Utils.OutputItem> outputs = new ArrayList<>();
        List<String> csv = new ArrayList<>();
        csv.add("Graph_ID,Vertices,Edges,Prim_Cost,Kruskal_Cost,Prim_Time_ms,Kruskal_Time_ms,Prim_Ops,Kruskal_Ops,HasMST");

        int graphId = 1;
        for (Graph g : graphs) {
            AlgorithmResult primRes = Prim.run(g);
            AlgorithmResult kruskalRes = Kruskal.run(g);

            Utils.OutputItem item = new Utils.OutputItem();
            item.graphId = graphId;
            item.inputStats = new Utils.InputStats(g.vertexCount(), g.edgeCount());

            Utils.AlgoBlock p = new Utils.AlgoBlock();
            p.mst_edges = primRes.mstEdges;
            p.total_cost = primRes.totalCost;
            p.operations_count = primRes.operationsCount;
            p.execution_time_ms = primRes.executionTimeMs;
            item.prim = p;

            Utils.AlgoBlock k = new Utils.AlgoBlock();
            k.mst_edges = kruskalRes.mstEdges;
            k.total_cost = kruskalRes.totalCost;
            k.operations_count = kruskalRes.operationsCount;
            k.execution_time_ms = kruskalRes.executionTimeMs;
            item.kruskal = k;

            outputs.add(item);

            boolean hasMST = primRes.hasMST && kruskalRes.hasMST;
            String row = String.format(Locale.US,
                "%d,%d,%d,%d,%d,%.4f,%.4f,%d,%d,%s",
                graphId, g.vertexCount(), g.edgeCount(),
                primRes.totalCost, kruskalRes.totalCost,
                primRes.executionTimeMs, kruskalRes.executionTimeMs,
                primRes.operationsCount, kruskalRes.operationsCount,
                hasMST ? "TRUE" : "FALSE"
            );
            csv.add(row);

            graphId++;
        }

        Utils.writeOutput(outputPath, outputs);
        CsvWriter.writeSummary(csvPath, csv);

        System.out.println("Processing completed. Output written to:");
        System.out.println(" - " + outputPath);
        System.out.println(" - " + csvPath);
    }
}
