package graph.scc;

import graph.common.Graph;
import java.util.*;

public class TarjanSCC {
    private final Graph g;
    private int time = 0, compCount = 0;
    private final int[] disc, low, comp;
    private final boolean[] inStack;
    private final Deque<Integer> st = new ArrayDeque<>();

    public TarjanSCC(Graph g){
        this.g = g;
        int n = g.n;
        disc = new int[n];
        Arrays.fill(disc, -1);
        low = new int[n];
        comp = new int[n];
        Arrays.fill(comp, -1);
        inStack = new boolean[n];
        for(int i=0;i<n;i++) if(disc[i]==-1) dfs(i);
    }

    private void dfs(int u){
        disc[u]=low[u]=time++;
        st.push(u); inStack[u]=true;
        for(var e: g.adj.get(u)){
            int v=e.to;
            if(disc[v]==-1){ dfs(v); low[u]=Math.min(low[u], low[v]); }
            else if(inStack[v]) low[u]=Math.min(low[u], disc[v]);
        }
        if(low[u]==disc[u]){ // root of SCC
            while(true){
                int v=st.pop(); inStack[v]=false; comp[v]=compCount;
                if(v==u) break;
            }
            compCount++;
        }
    }

    public int[] componentIds(){ return comp; }
    public int count(){ return compCount; }

    public List<List<Integer>> components(){
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<compCount;i++) list.add(new ArrayList<>());
        for(int v=0; v<g.n; v++) list.get(comp[v]).add(v);
        return list;
    }

    /** Build condensation DAG where each SCC is a node. */
    public Graph buildCondensation(){
        Graph dag = new Graph(compCount, true);
        Set<Long> seen = new HashSet<>();
        for(int u=0; u<g.n; u++){
            int cu = comp[u];
            for(var e: g.adj.get(u)){
                int cv = comp[e.to];
                if(cu!=cv){
                    long key = ((long)cu<<32) | (cv & 0xffffffffL);
                    if(seen.add(key)) dag.addEdge(cu, cv, e.w);
                }
            }
        }
        return dag;
    }
}
