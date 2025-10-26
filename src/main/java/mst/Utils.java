package mst;

import com.google.gson.*;
import com.google.gson.annotations.SerializedName;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Utils {
    static class JsonEdge {
        String from;
        String to;
        int weight;
    }
    static class JsonGraph {
        int id;
        List<String> nodes;
        List<JsonEdge> edges;
    }
    static class InputData {
        List<JsonGraph> graphs;
    }

    public static List<Graph> readGraphs(String path) throws IOException {
        String json = Files.readString(Paths.get(path), StandardCharsets.UTF_8);
        Gson gson = new Gson();
        InputData in = gson.fromJson(json, InputData.class);
        List<Graph> out = new ArrayList<>();
        for (JsonGraph jg : in.graphs) {
            List<String> nodes = new ArrayList<>(jg.nodes);
            List<Edge> edges = new ArrayList<>();
            for (JsonEdge je : jg.edges) {
                edges.add(new Edge(je.from, je.to, je.weight));
            }
            out.add(new Graph(nodes, edges));
        }
        return out;
    }

    // For writing output.json in the assignment's required format
    static class AlgoBlock {
        List<Edge> mst_edges;
        int total_cost;
        long operations_count;
        double execution_time_ms;
    }
    static class InputStats {
        int vertices;
        int edges;
        InputStats(int v, int e){ this.vertices=v; this.edges=e; }
    }
    static class OutputItem {
        @SerializedName("graph_id")
        int graphId;
        @SerializedName("input_stats")
        InputStats inputStats;
        AlgoBlock prim;
        AlgoBlock kruskal;
    }
    static class OutputWrap {
        List<OutputItem> results = new ArrayList<>();
    }

    public static void writeOutput(String path, List<OutputItem> items) throws IOException {
        OutputWrap wrap = new OutputWrap();
        wrap.results.addAll(items);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(wrap);
        Files.writeString(Paths.get(path), json, StandardCharsets.UTF_8);
    }
}
