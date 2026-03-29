public class FloydWarshall {
    final static int INF = 99999; 

    public void solve(int[][] graph, int V) {
        int[][] dist = new int[V][V];

        // 1. Initialize the distance matrix
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        // 2. Check every intermediate vertex (k)
        for (int k = 0; k < V; k++) {
            // Pick all vertices as source one by one (i)
            for (int i = 0; i < V; i++) {
                // Pick all vertices as destination for the above picked source (j)
                for (int j = 0; j < V; j++) {
                    
                    // TODO: The core update logic goes here!
                    if (dist[i][k] >= INF || dist[k][j] >= INF) {
                        continue;
                    }
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    
                }
            }
        }
    }
}