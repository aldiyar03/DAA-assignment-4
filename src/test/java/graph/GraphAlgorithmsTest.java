package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import util.GraphIO;
import graph.common.Graph;
import graph.scc.TarjanSCC;
import graph.topo.KahnTopo;
import graph.dagsp.DagSP;

public class GraphAlgorithmsTest {
    @Test
    public void testSCCOnSample() throws Exception {
        GraphIO.Loaded L = GraphIO.load("data/sample_tasks.json");
        Graph g = L.g;
        TarjanSCC scc = new TarjanSCC(g);
        assertEquals(6, scc.count(), "There should be 6 SCCs on sample");
        // {1,2,3} is a cycle -> one SCC; others singletons
        boolean found123 = scc.components().stream().anyMatch(c -> c.size()==3 && c.contains(1)&&c.contains(2)&&c.contains(3));
        assertTrue(found123);

        int[] comp = scc.componentIds();
        int c123 = comp[1];
        assertEquals(c123, comp[2]);
        assertEquals(c123, comp[3]);
        // 0,4,5,6,7 should be singletons and different from c123
        int[] singles = {0,4,5,6,7};
        java.util.Set<Integer> uniq = new java.util.HashSet<>();
        for (int v : singles) {
            assertNotEquals(c123, comp[v]);
            uniq.add(comp[v]);
        }
        assertEquals(singles.length, uniq.size());

    }

    @Test
    public void testTopoOnCondensation() throws Exception {
        GraphIO.Loaded L = GraphIO.load("data/sample_tasks.json");
        TarjanSCC scc = new TarjanSCC(L.g);
        Graph dag = scc.buildCondensation();
        var topo = KahnTopo.order(dag);
        assertEquals(dag.n, topo.size());
    }

    @Test
    public void testDagSP() throws Exception {
        GraphIO.Loaded L = GraphIO.load("data/sample_tasks.json");
        TarjanSCC scc = new TarjanSCC(L.g);
        Graph dag = scc.buildCondensation();
        int sComp = scc.componentIds()[L.source];
        var res = DagSP.shortest(dag, sComp);
        for(int d: res.dist()){
            assertTrue(d >= 0 || d == Integer.MAX_VALUE);
        }
        var res2 = DagSP.longest(dag, sComp);
        // longest should be >= shortest for any reachable node
        for(int i=0;i<dag.n;i++){
            if(res.dist()[i] != Integer.MAX_VALUE){
                assertTrue(res2.dist()[i] >= res.dist()[i]);
            }
        }
    }
}
