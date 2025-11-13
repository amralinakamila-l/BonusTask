package org.example.algorithms;

import org.example.graph.Edge;
import org.example.graph.Graph;
import java.util.*;

public class KruskalMST {
    private static class DSU {
        int[] parent, rank;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            if (parent[x] != x)
                parent[x] = find(parent[x]);
            return parent[x];
        }
        void union(int a, int b) {
            int pa = find(a), pb = find(b);
            if (pa == pb) return;
            if (rank[pa] < rank[pb]) parent[pa] = pb;
            else if (rank[pb] < rank[pa]) parent[pb] = pa;
            else { parent[pb] = pa; rank[pa]++; }
        }
    }

    public static List<Edge> buildMST(Graph graph) {
        List<Edge> mst = new ArrayList<>();
        DSU dsu = new DSU(graph.vertices);
        Collections.sort(graph.edges);

        for (Edge e : graph.edges) {
            if (dsu.find(e.src) != dsu.find(e.dest)) {
                mst.add(e);
                dsu.union(e.src, e.dest);
            }
        }
        return mst;
    }
}
