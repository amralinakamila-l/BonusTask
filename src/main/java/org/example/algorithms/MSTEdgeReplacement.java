package org.example.algorithms;

import org.example.graph.Edge;
import org.example.graph.Graph;

import java.util.*;

public class MSTEdgeReplacement {

    public static Edge findReplacementEdge(Graph graph, List<Edge> mstEdges, Edge edgeToRemove) {
        // 1. Убираем выбранное ребро
        Set<Edge> mstSet = new HashSet<>(mstEdges);
        mstSet.remove(edgeToRemove);

        // 2. Находим компоненты после удаления
        Map<Integer, Integer> comp = findComponents(graph.vertices, mstSet);

        int compA = comp.get(edgeToRemove.src);
        int compB = comp.get(edgeToRemove.dest);

        // 3. Ищем минимальное ребро, соединяющее две компоненты
        Edge replacement = null;
        int minWeight = Integer.MAX_VALUE;

        for (Edge e : graph.edges) {
            int c1 = comp.get(e.src);
            int c2 = comp.get(e.dest);
            if (c1 != c2 && ((c1 == compA && c2 == compB) || (c1 == compB && c2 == compA))) {
                if (e.weight < minWeight) {
                    minWeight = e.weight;
                    replacement = e;
                }
            }
        }

        return replacement;
    }

    private static Map<Integer, Integer> findComponents(int n, Set<Edge> edges) {
        Map<Integer, Integer> comp = new HashMap<>();
        for (int i = 0; i < n; i++) comp.put(i, -1);

        int id = 0;
        for (int i = 0; i < n; i++) {
            if (comp.get(i) == -1) {
                dfs(i, id++, edges, comp);
            }
        }
        return comp;
    }
    public static Map<Integer, Integer> debugComponents(Graph graph, List<Edge> mstEdges, Edge removed) {
        Set<Edge> mstSet = new HashSet<>(mstEdges);
        mstSet.remove(removed);
        return findComponents(graph.vertices, mstSet);
    }


    private static void dfs(int node, int id, Set<Edge> edges, Map<Integer, Integer> comp) {
        comp.put(node, id);
        for (Edge e : edges) {
            if (e.src == node && comp.get(e.dest) == -1)
                dfs(e.dest, id, edges, comp);
            else if (e.dest == node && comp.get(e.src) == -1)
                dfs(e.src, id, edges, comp);
        }
    }

    public static void printComponents(Map<Integer, Integer> components) {
        // Группируем вершины по компонентам
        Map<Integer, List<String>> grouped = new HashMap<>();
        for (var entry : components.entrySet()) {
            int vertex = entry.getKey();
            int comp = entry.getValue();
            grouped.computeIfAbsent(comp, k -> new ArrayList<>())
                    .add(String.valueOf((char) ('A' + vertex)));
        }

        System.out.println(" Components after removing the edge:");
        for (var entry : grouped.entrySet()) {
            int compId = entry.getKey();
            List<String> verts = entry.getValue();
            System.out.println("Component " + compId + ": " + String.join(", ", verts));
        }
    }

}
