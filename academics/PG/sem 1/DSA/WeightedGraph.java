import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Queue;
import java.util.LinkedList;

public class WeightedGraph {
    static class Edge {
        int src;
        int dest;
        int wgt;

        public Edge(int src, int dest, int wgt) {
            this.src = src;
            this.dest = dest;
            this.wgt = wgt;
        }
    }

    public static void createSpaceForEdge(List<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }
    }

    // Adjacency List  
    public static void createGraph(List<Edge>[] graph) {
        createSpaceForEdge(graph);

        graph[0].add(new Edge(0, 2, 2));
        graph[1].add(new Edge(1, 2, 10));
        graph[1].add(new Edge(1, 3, 0));
        graph[2].add(new Edge(2, 0, 2));
        graph[2].add(new Edge(2, 1, 10));
        graph[2].add(new Edge(2, 3, -1));
        graph[3].add(new Edge(3, 1, 0));
        graph[3].add(new Edge(3, 2, -1));
    }

    // Breadth First Search (BFS)
    public static void BFS(List<Edge>[] graph) {
        boolean[] visited = new boolean[graph.length];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < visited.length; i++) {
            visited[i] = false;
        }

        q.add(0);

        while (!q.isEmpty()) {
            int curr = q.remove();
            if (visited[curr] != true) {
                visited[curr] = true;
                System.out.print(curr + " ");
                for (int i = 0; i < graph[curr].size(); i++) {
                    q.add(graph[curr].get(i).dest);
                }
            }
        }
    }

    public static void bfsConnected(List<Edge>[] graph) {
        boolean[] visited = new boolean[graph.length];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                q.add(i);
                visited[i] = true; 
                
                while (!q.isEmpty()) {
                    int curr = q.remove();
                    System.out.print(curr + " ");
                    
                    for (int j = 0; j < graph[curr].size(); j++) {
                        int neighbor = graph[curr].get(j).dest;
                        if (!visited[neighbor]) {
                            q.add(neighbor);
                            visited[neighbor] = true; 
                        }
                    }
                }
            }
        }
    }

    // Depth First Search (DFS)
    public static boolean[] createBoolArray(int len) {
        boolean[] visited = new boolean[len];
        for (int i = 0; i < len; i++) {
            visited[i] = false;
        }
        return visited;
    }

    // Changed parameter from ArrayList<Edge>[] to List<Edge>[] to match main
    public static void dfs(List<Edge>[] graph, int curr, boolean[] visited) {
        System.out.print(curr + " ");
        visited[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            int neighbour = graph[curr].get(i).dest;
            if (!visited[neighbour]) {
                dfs(graph, neighbour, visited);
            }
        }
    }

    public static int intInput() throws IOException {
        System.out.print("Input the number of vertices (minimum 4): ");
        InputStreamReader iSR = new InputStreamReader(System.in);
        BufferedReader bF = new BufferedReader(iSR);
        String out = bF.readLine();
        return Integer.parseInt(out);
    }

    public static void main(String[] args) throws IOException {
        int v = intInput();
        
        // Safeguard: Since createGraph adds edges up to index 3, 
        // we must ensure 'v' is at least 4 to prevent a crash.
        if (v < 4) {
            System.out.println("Setting vertices to 4 to support hardcoded graph.");
            v = 4;
        }

        @SuppressWarnings("unchecked")
        List<Edge>[] graph = new ArrayList[v];
        
        createGraph(graph);

        System.out.println("\n--- Running BFS ---");
        BFS(graph);
        System.out.println(); // Prints a new line for spacing

        System.out.println("\n--- Running DFS ---");
        boolean[] visited = createBoolArray(graph.length);
        dfs(graph, 0, visited);
        System.out.println();
    }
}