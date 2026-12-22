import java.util.List ;
import java.util.ArrayList ;
import java.util.HashMap;
import java.io.BufferedReader; 
import java.io.InputStreamReader ; 
import java.io.IOException ; 

// Graphs Node known as Vertex 
/*   link Joining two nodes known as edge 
    undirection (just link ) it can be unidirectional or bidirectional (like single and double linked list)
    and also it can be weighted or unweighted (cost of a edge )
*/
// Neighbor : all the nodes connected to the current node 

/* Sorting a Graph 
    Adjacency List
        - list of list (do this via arraylist of arraylist or arrayList [] or hashmap )
    Adjacency Matrix
    Edge List
    2D Matrix (Implicit Graph) 
*/
public class GraphBasic{ 
    public static class Edge{ 
        int  src ; 
        int dest ;  

        Edge(int s ,int d){ 
            this.src = s ; 
            this.dest = d; 
        }
    }
    //  Adjacency List vertex wise  using ArrayList and []
    public static void createGraph(ArrayList<Edge> [] graph){ 
        // by default all the place in the graph array consists a garbage or null we replace that with initializing a arraylist of Edge at each location 
        for (int i = 0 ; i < graph.length ; i ++ ){ 
            graph[i] = new ArrayList<Edge>() ;
        }
        graph[0].add(new Edge (0, 2)) ;
        graph[1].add (new Edge( 1, 2)); 
        graph[1].add(new Edge( 1,  3));
        graph[2].add (new Edge ( 2,  0));
        graph[2].add (new Edge ( 2,  1)) ;
        graph[2].add (new Edge( 2,  3));
        graph[3].add (new Edge(3,  1)); 
        graph[3].add(new Edge( 2,0 )) ;
    }

    public static List<Integer> getNeighbours(ArrayList<Edge>[] graph , int vertex ){ 
        List<Integer> neighbours = new ArrayList<>() ;
        for (int i = 0 ; i < graph[vertex].size() ; i++ ){ 
            neighbours.add(graph[vertex].get(i).dest);
        }
        return neighbours ; 
    }

    public static void main(String[] args)throws IOException{ 
        InputStreamReader iSR = new  InputStreamReader(System.in) ;
        BufferedReader br = new BufferedReader(iSR) ;
        int v  = 0 ; 
        String input = br.readLine().trim();
        try {
            v = Integer.parseInt(input);
            System.out.println("Valid integer: " + v);
        } catch (NumberFormatException e) {
            System.out.println("Not an integer! The user entered: " + input);
        }
        
        @SuppressWarnings("unchecked") // only use in ides 
        ArrayList<Edge> [] graph = new ArrayList[v] ; 
        createGraph(graph) ;
        List<Integer> nOfOne = getNeighbours(graph , 1 ) ; 
        System.out.println(graph[0].get(0).src + "," +graph[0].get(0).dest) ;
        System.out.println(nOfOne) ; 
    }
}