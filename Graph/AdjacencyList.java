import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class AdjacencyList {

    static void addEdge(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    static void printGraph(ArrayList<ArrayList<Integer>> adj) {
        for (int i = 0; i < adj.size(); i++) {
            System.out.print(i + " -> ");
            for (int j = 0; j < adj.get(i).size(); j++) {
                System.out.print(adj.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }

    static void BFS(ArrayList<ArrayList<Integer>> adj, int s, boolean[] visited) {
        visited[s] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        while (q.isEmpty() == false) {
            int x = q.poll();
            System.out.print(x + " "); 
            for(int u : adj.get(x)) {
                if (visited[u]== false) {
                    visited[u] = true;
                    q.add(u);
                }
            }
        }
    }

    static void BFSDis(ArrayList<ArrayList<Integer>> adj, int v) {
        boolean[] visited = new boolean[v+1];
        for (int i = 0; i < v; i++) {
            if (visited[i] == false) {
                BFS(adj, i, visited);
            }
        }
    }

    

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertices present: ");
        int v = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>(v);

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();
        System.out.println("Enter your vertices: ");
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int f = sc.nextInt();
            addEdge(adj, u, f);
        }
        System.out.println("Your graph represntation: ");
        printGraph(adj);
        sc.close();
        BFSDis(adj, v);
    }
    
}
