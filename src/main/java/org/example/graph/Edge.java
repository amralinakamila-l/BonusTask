package org.example.graph;

public class Edge implements Comparable<Edge> {
    public int src, dest, weight;

    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }


    public String vertexName(int v) {
        return String.valueOf((char) ('A' + v));
    }

    @Override
    public String toString() {
        return "(" + vertexName(src) + " - " + vertexName(dest) + ", w=" + weight + ")";
    }
}

