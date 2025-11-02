package util;

import graph.common.Graph;
import graph.scc.TarjanSCC;
import graph.topo.KahnTopo;
import graph.dagsp.DagSP;

import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String input = (args.length>0)? args[0] : "data/sample_tasks.json";
        GraphIO.Loaded loaded = GraphIO.load(input);
        Graph g = loaded.g;
        System.out.println("Loaded graph: n=" + g.n + ", m=" + g.edgeCount() + ", directed=" + g.directed);
        // 1) SCC + condensation
        TarjanSCC scc = new TarjanSCC(g);
        var comps = scc.components();
        System.out.println("SCC count = " + scc.count());
        for(int i=0;i<comps.size();i++){
            System.out.println("SCC#" + i + " -> " + comps.get(i));
        }
        Graph dag = scc.buildCondensation();
        System.out.println("Condensation DAG: nodes=" + dag.n + ", edges=" + dag.edgeCount());

        // 2) topo order of condensation
        var topo = KahnTopo.order(dag);
        System.out.println("Topo order (components): " + topo);

        // derive order of original tasks by component order
        List<Integer> derived = new ArrayList<>();
        for(int c: topo){
            List<Integer> bucket = comps.get(c);
            derived.addAll(bucket);
        }
        System.out.println("Derived order of original tasks: " + derived);

        // 3) DAG shortest + longest from source component of original source
        int srcTask = loaded.source;
        int srcComp = scc.componentIds()[srcTask];
        System.out.println("Source task=" + srcTask + " lies in component " + srcComp);

        var sp = DagSP.shortest(dag, srcComp);
        var lp = DagSP.longest(dag, srcComp);

        // choose a target as last in topo
        int tComp = topo.get(topo.size()-1);
        System.out.println("Shortest distance to last comp " + tComp + " = " + sp.dist()[tComp]);
        System.out.println("Longest (critical) distance to last comp " + tComp + " = " + lp.dist()[tComp]);
        System.out.println("Critical path (component ids): " + DagSP.reconstructPath(tComp, lp.parent()));
        System.out.println("Shortest optimal path (component ids): " + DagSP.reconstructPath(tComp, sp.parent()));
    }
}
