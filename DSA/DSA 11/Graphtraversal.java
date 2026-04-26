import java.util.*;

public class Graphtraversal {
    private Map<Integer, List<Integer>> adjacencyList = new HashMap<>();

    public void addNode(int data) {
        adjacencyList.putIfAbsent(data, new ArrayList<>());
    }

    public void addEdge(int v, int u) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
        adjacencyList.putIfAbsent(u, new ArrayList<>());
        adjacencyList.get(v).add(u);
        adjacencyList.get(u).add(v);
    }

    public void bfs(int data) {
        if (!adjacencyList.containsKey(data)) return;

        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(data);
        visited.add(data);

        System.out.println("BFS:");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbour : adjacencyList.get(current)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }
        System.out.println();
    }

    public void dfs(int data) {
        Set<Integer> visited = new HashSet<>();
        System.out.println("DFS:");
        dfsHelper(data, visited);
        System.out.println();
    }

    private void dfsHelper(int node, Set<Integer> visited) {
        if (visited.contains(node)) return;

        visited.add(node);
        System.out.print(node + " ");

        for (int neighbour : adjacencyList.get(node)) {
            dfsHelper(neighbour, visited);
        }
    }

    public void countNodes() {
        System.out.println("Number of nodes: " + adjacencyList.size());
    }

    public void countOccurrences(int target) {
        int count = 0;
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyList.entrySet()) {
            for (int neighbour : entry.getValue()) {
                if (neighbour == target) {
                    count++;
                }
            }
        }
        System.out.println("Node " + target + " appears " + count + " times in adjacency lists.");
    }


    public static void main(String[] args) {
        Graphtraversal g = new Graphtraversal();

        g.addNode(0);
        g.addNode(1);
        g.addNode(2);
        g.addNode(3);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2); h
        g.addEdge(2, 3);

        g.bfs(2);
        g.dfs(2);

        g.countNodes();
        g.countOccurrences(2);
       
    }
}