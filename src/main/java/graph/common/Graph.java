package graph.common;

import java.util.*;

/** Directed weighted graph with 0..n-1 vertices. */
public class Graph {
    public final int n;
    public final boolean directed;
    public final List<List<Edge>> adj;

    public static class Edge {
        public final int to;
        public final int w;
        public Edge(int to, int w){ this.to=to; this.w=w; }
        @Override public String toString(){ return "(" + to + "," + w + ")"; }
    }

    public Graph(int n, boolean directed){
        this.n = n;
        this.directed = directed;
        this.adj = new ArrayList<>(n);
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v, int w){
        adj.get(u).add(new Edge(v,w));
        if(!directed) adj.get(v).add(new Edge(u,w));
    }

    public Graph reverse(){
        Graph r = new Graph(n, directed);
        for(int u=0;u<n;u++){
            for(Edge e: adj.get(u)){
                r.addEdge(e.to, u, e.w);
            }
        }
        return r;
    }

    public int edgeCount(){
        int c=0;
        for(var lst: adj) c += lst.size();
        return c;
    }
}
