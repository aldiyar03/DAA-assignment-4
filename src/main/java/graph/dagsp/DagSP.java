package graph.dagsp;

import graph.common.Graph;
import graph.topo.KahnTopo;
import java.util.*;

public class DagSP {
    /** Returns distances array from source s (Integer.MAX_VALUE = INF) and parent array for path. */
    public static Result shortest(Graph dag, int s){
        List<Integer> topo = KahnTopo.order(dag);
        int n = dag.n;
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[s]=0;
        for(int u: topo){
            if(dist[u]==Integer.MAX_VALUE) continue;
            for(var e: dag.adj.get(u)){
                int v=e.to;
                long cand = (long)dist[u] + e.w;
                if(cand < dist[v]){
                    dist[v] = (int)cand;
                    parent[v] = u;
                }
            }
        }
        return new Result(dist, parent);
    }

    /** Longest path in DAG via max-DP along topo order (assumes non-negative weights). */
    public static Result longest(Graph dag, int s){
        List<Integer> topo = KahnTopo.order(dag);
        int n = dag.n;
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MIN_VALUE/4);
        Arrays.fill(parent, -1);
        dist[s]=0;
        for(int u: topo){
            if(dist[u]==Integer.MIN_VALUE/4) continue;
            for(var e: dag.adj.get(u)){
                int v=e.to;
                int cand = dist[u] + e.w;
                if(cand > dist[v]){
                    dist[v] = cand;
                    parent[v] = u;
                }
            }
        }
        return new Result(dist, parent);
    }

    public static List<Integer> reconstructPath(int t, int[] parent){
        List<Integer> path = new ArrayList<>();
        for(int v=t; v!=-1; v=parent[v]) path.add(v);
        Collections.reverse(path);
        return path;
    }

    public record Result(int[] dist, int[] parent) {}
}
