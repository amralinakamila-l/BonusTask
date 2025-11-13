# MST Edge Removal and Replacement (Bonus Task)

## Project Description

This project solves the task of **finding a replacement edge to restore a Minimum Spanning Tree (MST)** after removing a single edge.  
Implemented in Java, it demonstrates:

- Building an MST using **Kruskal’s algorithm**
- Using **Disjoint Set Union (DSU / Union-Find)** for component tracking
- Identifying connected components after edge removal and finding a minimal edge to reconnect them

This project was implemented as a **Bonus Task** (5% toward the final assignment grade).

---

## How the Code Works

1. **Building the MST:**  
   Kruskal’s algorithm is used because it allows:

    - Sorting all edges by weight
    - Adding edges only if they do not form a cycle
    - Efficiently checking connectivity using DSU

   Kruskal is chosen because it is straightforward for this task and works well with edge removal and replacement. Prim’s algorithm is not required here.

2. **Removing an edge from the MST:**
    - One edge from the MST is selected for removal
    - After removal, the MST splits into two disconnected components
    - Components are identified using DFS and DSU

3. **Finding a replacement edge:**
    - The program searches for the minimum-weight edge connecting the two components
    - Adding this edge restores the MST with the minimal total weight

4. **Output:**
    - All MST edges are displayed before removal
    - The removed edge and the resulting components
    - The replacement edge
    - The new MST after restoration
    - Vertices are labeled with letters (A, B, C…), and components are shown as groups for clarity

---

## Project Structure

mst-edge-replacement/
│
├─ src/
│  └─ org/example/
│     ├─ Main.java
│     ├─ graph/
│     │  ├─ Edge.java
│     │  └─ Graph.java
│     └─ algorithms/
│        ├─ KruskalMST.java
│        └─ MSTEdgeReplacement.java
│
└─ README.md



=== Original MST ===

(B - C, w=1)

(B - D, w=2)

(D - E, w=2)

(A - C, w=3)

(E - F, w=6)

Removed edge: (B - D, w=2)

Components after removing the edge:
Component 0: A, B, C

Component 1: D, E, F

Replacement edge: (B - D, w=2)

=== New MST ===

(B - C, w=1)

(D - E, w=2)

(A - C, w=3)

(E - F, w=6)

(B - D, w=2)