import java.util.*;

public class Graph {

    private int V;
    private List<List<Integer>> adj;

    // Constructor: create an empty neighbor list for every vertex
    public Graph(int V) {
        this.V = V;
        adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Add an undirected edge between two vertices
    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u); // Remove this line for a directed graph
    }

    // Return the neighbors of a vertex
    public List<Integer> neighbors(int u) {
        return adj.get(u);
    }

    // Print the adjacency list
    public void printGraph() {
        for (int i = 0; i < V; i++) {
            System.out.println(i + ": " + adj.get(i));
        }
    }

    // Recursive Depth-First Search
    public void dfsFrom(int start) {
        boolean[] visited = new boolean[V];
        dfsHelper(start, visited);
        System.out.println();
    }

    private void dfsHelper(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        for (int v : neighbors(u)) {
            if (!visited[v]) {
                dfsHelper(v, visited);
            }
        }
    }

    // Iterative Depth-First Search using a stack
    public void dfsIterative(int start) {
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.pop();

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            System.out.print(u + " ");

            List<Integer> nbrs = neighbors(u);
            for (int i = nbrs.size() - 1; i >= 0; i--) {
                int v = nbrs.get(i);
                if (!visited[v]) {
                    stack.push(v);
                }
            }
        }

        System.out.println();
    }

    // Breadth-First Search using a queue
    public void bfs(int start) {
        boolean[] visited = new boolean[V];
        int[] dist = new int[V];
        int[] parent = new int[V];

        Arrays.fill(dist, -1);
        Arrays.fill(parent, -1);

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        dist[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            System.out.print(u + " ");

            for (int v : neighbors(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    dist[v] = dist[u] + 1;
                    parent[v] = u;
                    queue.offer(v);
                }
            }
        }

        System.out.println();
        System.out.println("Distances: " + Arrays.toString(dist));
        System.out.println("Parents: " + Arrays.toString(parent));
    }

    // Count connected components
    public int countComponents() {
        boolean[] visited = new boolean[V];
        int count = 0;

        for (int u = 0; u < V; u++) {
            if (!visited[u]) {
                count++;
                markVisited(u, visited);
            }
        }

        return count;
    }

    private void markVisited(int u, boolean[] visited) {
        visited[u] = true;

        for (int v : neighbors(u)) {
            if (!visited[v]) {
                markVisited(v, visited);
            }
        }
    }

    // Check whether the graph is bipartite using BFS
    public boolean isBipartite() {
        int[] color = new int[V];
        Arrays.fill(color, -1);

        for (int s = 0; s < V; s++) {
            if (color[s] != -1) {
                continue;
            }

            Queue<Integer> queue = new LinkedList<>();
            color[s] = 0;
            queue.offer(s);

            while (!queue.isEmpty()) {
                int u = queue.poll();

                for (int v : neighbors(u)) {
                    if (color[v] == -1) {
                        color[v] = 1 - color[u];
                        queue.offer(v);
                    } else if (color[v] == color[u]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    // Main method
    public static void main(String[] args) {
        Graph graph = new Graph(5);

        // Build the example graph from Module 9
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        System.out.println("ADJACENCY LIST:");
        graph.printGraph();

        System.out.println("\\nRECURSIVE DFS:");
        graph.dfsFrom(0);

        System.out.println("\\nITERATIVE DFS:");
        graph.dfsIterative(0);

        System.out.println("\\nBREADTH-FIRST SEARCH:");
        graph.bfs(0);

        System.out.println("\\nCONNECTED COMPONENTS:");
        System.out.println(graph.countComponents());

        System.out.println("\\nBIPARTITE CHECK:");
        System.out.println(graph.isBipartite());
    }
}
