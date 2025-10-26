package mst;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class CsvWriter {
    public static void writeSummary(String path, List<String> rows) throws IOException {
        // rows already contain header and CSV-formatted lines
        StringBuilder sb = new StringBuilder();
        for (String r : rows) {
            sb.append(r).append("\n");
        }
        Files.writeString(Paths.get(path), sb.toString(), StandardCharsets.UTF_8);
    }
}
