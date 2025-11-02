package graph.topo;

import graph.common.Graph;
import java.util.*;

public class KahnTopo {
    public static List<Integer> order(Graph dag){
        int n=dag.n;
        int[] indeg = new int[n];
        for(int u=0;u<n;u++) for(var e: dag.adj.get(u)) indeg[e.to]++;
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i=0;i<n;i++) if(indeg[i]==0) dq.add(i);
        List<Integer> res = new ArrayList<>();
        while(!dq.isEmpty()){
            int u=dq.remove();
            res.add(u);
            for(var e: dag.adj.get(u)){
                if(--indeg[e.to]==0) dq.add(e.to);
            }
        }
        if(res.size()!=n) throw new IllegalStateException("Graph is not a DAG");
        return res;
    }
}
