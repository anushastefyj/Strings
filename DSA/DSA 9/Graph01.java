import java.util.*;

class Graph01 {

    private int vertices;
    List<List<Integer>> adjacencyList;

    public Graph01(int v) {
        this.vertices = v;
        adjacencyList = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add Edge (Undirected)
    public void addEdge(int u, int v) {
        adjacencyList.get(u).add(v);
        adjacencyList.get(v).add(u);
    }

    // Remove Edge
    public void removeEdge(int u, int v) {
        adjacencyList.get(u).remove(Integer.valueOf(v));
        adjacencyList.get(v).remove(Integer.valueOf(u));
    }

    // Check if connected
    public boolean isConnected(int u, int v) {
        return adjacencyList.get(u).contains(v);
    }

    // Total edges
    public int totalEdges() {
        int total = 0;
        for (List<Integer> list : adjacencyList) {
            total += list.size();
        }
        return total / 2; // undirected graph
    }

    // Print graph
    public void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " → " + adjacencyList.get(i));
        }
    }
    public int countNodes() {
        int count = 0;
        for(Integer key : adjacencyList.keySet()) { 
            count++;                        
    }
    return count;
    }
    public void countofedges(int u, int v) {
        public int countEdges() {
    int count = 0;
    for (int v : adjacencyList.keySet())
        count += adjacencyList.get(v).size();
    return count/2; 
    }
    
}
    // MAIN
    public static void main(String[] args) {

        Graph01 graph = new Graph01(6);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);

        System.out.println("Graph:");
        graph.printGraph();
        System.out.println("\n0 connected to 1? " + graph.isConnected(0, 1));
        System.out.println("0 connected to 5? " + graph.isConnected(0, 5));

        System.out.println("\nTotal edges = " + graph.totalEdges());

        graph.removeEdge(0, 1);

        System.out.println("\nAfter removing edge (0,1):");
        graph.printGraph();

        System.out.println("\nTotal edges = " + graph.totalEdges());
    }
}
