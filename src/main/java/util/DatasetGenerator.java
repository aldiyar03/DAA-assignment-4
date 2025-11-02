package util;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class DatasetGenerator {
    static class Edge { int u,v,w; Edge(int u,int v,int w){this.u=u;this.v=v;this.w=w;}}
    static Random rnd = new Random(42);

    public static void main(String[] args) throws Exception {
        Path base = Path.of("data");
        Files.createDirectories(base.resolve("small"));
        Files.createDirectories(base.resolve("medium"));
        Files.createDirectories(base.resolve("large"));

        generateCategory(base.resolve("small"), 3, 6, 10, new int[]{1,2});
        generateCategory(base.resolve("medium"), 3, 10, 20, new int[]{2,3,4});
        generateCategory(base.resolve("large"), 3, 20, 50, new int[]{3,4,5,6});
    }

    static void generateCategory(Path dir, int variants, int nMin, int nMax, int[] cyclesOpt) throws IOException {
        for(int k=1;k<=variants;k++){
            int n = nMin + rnd.nextInt(nMax - nMin + 1);
            boolean directed = true;
            int density = rnd.nextInt(3)+1; // 1..3
            int mTarget = Math.min(n*(n-1)/2, n * (2 + density)); // simple heuristic
            Set<Long> seen = new HashSet<>();
            List<Edge> edges = new ArrayList<>();
            while(edges.size()<mTarget){
                int u = rnd.nextInt(n);
                int v = rnd.nextInt(n);
                if(u==v) continue;
                long key = ((long)u<<32) | (v & 0xffffffffL);
                if(seen.add(key)){
                    int w = 1 + rnd.nextInt(9);
                    edges.add(new Edge(u,v,w));
                }
            }
            // add cycles sometimes
            int cycles = cyclesOpt[rnd.nextInt(cyclesOpt.length)];
            for(int c=0;c<cycles;c++){
                if(n<3) break;
                int a=rnd.nextInt(n), b=rnd.nextInt(n), c2=rnd.nextInt(n);
                if(a==b||b==c2||a==c2) continue;
                addUniqueEdge(edges, seen, a,b);
                addUniqueEdge(edges, seen, b,c2);
                addUniqueEdge(edges, seen, c2,a);
            }
            write(dir.resolve("graph_"+k+".json"), directed, n, edges, 0, "edge");
        }
    }

    static void addUniqueEdge(List<Edge> edges, Set<Long> seen, int u,int v){
        if(u==v) return;
        long key = ((long)u<<32) | (v & 0xffffffffL);
        if(seen.add(key)) edges.add(new Edge(u,v,1 + rnd.nextInt(9)));
    }

    static void write(Path path, boolean directed, int n, List<Edge> edges, int source, String weightModel) throws IOException {
        JsonObject root = new JsonObject();
        root.addProperty("directed", directed);
        root.addProperty("n", n);
        JsonArray arr = new JsonArray();
        for(Edge e: edges){
            JsonObject o = new JsonObject();
            o.addProperty("u", e.u);
            o.addProperty("v", e.v);
            o.addProperty("w", e.w);
            arr.add(o);
        }
        root.add("edges", arr);
        root.addProperty("source", source);
        root.addProperty("weight_model", weightModel);
        String json = new Gson().toJson(root);
        Files.writeString(path, json);
        System.out.println("Wrote " + path + " (n="+n+", m="+edges.size()+")");
    }
}
