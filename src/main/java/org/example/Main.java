package org.example;

import org.example.graph.*;
import org.example.algorithms.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(3, 4, 2);
        graph.addEdge(4, 5, 6);

        List<Edge> mst = KruskalMST.buildMST(graph);
        System.out.println("\nMST edges:");
        mst.forEach(System.out::println);

        // Remove one edge
        Edge removed = mst.get(1);
        System.out.println("\nRemoved edge: " + removed);

        // Find replacement
        Edge replacement = MSTEdgeReplacement.findReplacementEdge(graph, mst, removed);

        System.out.println("\nReplacement edge: " + replacement);
        if (replacement != null) {
            mst.remove(removed);
            mst.add(replacement);
        }

        System.out.println("\nNew MST:");
        mst.forEach(System.out::println);

        System.out.println("\nComponents after removing the edge:");
        var components = MSTEdgeReplacement.debugComponents(graph, mst, removed);
        for (int id : components.keySet()) {
            System.out.printf("Vertex %d -> Component %d%n", id, components.get(id));
        }

        MSTEdgeReplacement.printComponents(components);


    }
}
