import java.util.ArrayList;
import java.util.List;

public class GraphQues {
    
    // Declaring the graph using record 
    record Edge(int dest, int wgt) {}
    
    // Changed to static so it can be called easily from main
    public static List<Edge>[] buildGraph(int n, int[][] edges) { 
        @SuppressWarnings("unchecked")
        List<Edge>[] graph = new ArrayList[n]; 
        for(int i = 0; i < n; i++) { 
            graph[i] = new ArrayList<>(); 
        }
        for (int[] e : edges) { 
            int src = e[0];
            int dest = e[1];
            int wgt = e[2];

            // For undirected graph we use both 
            graph[src].add(new Edge(dest, wgt));
            graph[dest].add(new Edge(src, wgt)); 
        }
        
        return graph; 
    }

    // DFS method fixed to use standard backtracking
    public static void dfs(int curr, int tgt, boolean[] visited, List<Edge>[] graph, List<Integer> path, List<List<Integer>> paths) { 
        // 1. Add current node to path and mark as visited
        visited[curr] = true; 
        path.add(curr); 
        
        // 2. If we reach the target, save a copy of the current path
        if (curr == tgt) {
            paths.add(new ArrayList<>(path)); // Note: Must create a new ArrayList to copy the values
        } else {
            // 3. Otherwise, traverse all unvisited neighbours
            for (Edge e : graph[curr]) { 
                int neighbour = e.dest; 
                if (!visited[neighbour]) { 
                    dfs(neighbour, tgt, visited, graph, path, paths);
                }
            }
        }
        
        // 4. Backtrack: unmark the node and remove it from the current path so other routes can use it
        visited[curr] = false;
        path.remove(path.size() - 1);
    }

    // Wrapper method to initiate the DFS
    // time complexity (v^v)
    // this is not optimized if given in question they genrally give a small graph to work on 
    public static List<List<Integer>> srcToTgt(int src, int tgt, List<Edge>[] graph) { 
        boolean[] visited = new boolean[graph.length]; 
        List<Integer> path = new ArrayList<>(); 
        List<List<Integer>> paths = new ArrayList<>(); 
        
        // Start the DFS traversal
        dfs(src, tgt, visited, graph, path, paths); 
        
        return paths;
    }

     
    public static void srcToDestPaths( List<Edge>[] graph , boolean[] visited , int curr ,  String path , int tgt ){ 
        if ( curr == tgt ){ 
            System.out.print(path);  
            return ; 
        }

        for (Edge e : graph[curr]){ 
            int neighbour = e.dest ; 
            if(!visited[neighbour]){ 
                visited[neighbour] = true ; 
                srcToDestPaths(graph,visited, neighbour , path , tgt) ; 
                visited[neighbour] = false ; 
            }
        }
    }
    
    public static void main(String[] args) { 
        int n = 6;
        
        // Example graph edges: {source, destination, weight}
        int[][] edges = {
            {0, 1, 10}, {0, 2, 10},
            {1, 3, 10}, {2, 3, 10},
            {3, 4, 10}, {4, 5, 10},
            {3, 5, 10}
        };

        // Build the graph
        List<Edge>[] graph = buildGraph(n, edges);
        
        // Find all paths from 0 to 5
        int src = 0;
        int tgt = 5;
        List<List<Integer>> allPaths = srcToTgt(src, tgt, graph);
        
        // Print the result
        System.out.println("All paths from " + src + " to " + tgt + ":");
        for (List<Integer> path : allPaths) {
            System.out.println(path);
        }
    }
}