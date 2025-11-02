package util;

import com.google.gson.*;
import graph.common.Graph;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class GraphIO {
    public static class InputGraph {
        boolean directed;
        int n;
        List<JsonObject> edges;
        Integer source;
        String weight_model;
    }
    public static class Loaded {
        public final Graph g;
        public final int source;
        public final String weightModel;
        public Loaded(Graph g, int source, String weightModel){
            this.g=g; this.source=source; this.weightModel=weightModel;
        }
    }
    public static Loaded load(String path) throws IOException {
        String json = Files.readString(Path.of(path));
        Gson gson = new Gson();
        InputGraph data = gson.fromJson(json, InputGraph.class);
        Graph g = new Graph(data.n, data.directed);
        for(JsonObject e: data.edges){
            int u = e.get("u").getAsInt();
            int v = e.get("v").getAsInt();
            int w = e.has("w") ? e.get("w").getAsInt() : 1;
            g.addEdge(u,v,w);
        }
        int s = (data.source==null)?0:data.source;
        String wm = (data.weight_model==null)?"edge":data.weight_model;
        return new Loaded(g, s, wm);
    }
}
