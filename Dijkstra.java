public class Dijkstra {

    static final int V = 4;

    int minDistance(int dist[], boolean visited[]) {

        int min = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < V; i++) {

            if (!visited[i] && dist[i] < min) {
                min = dist[i];
                index = i;
            }
        }

        return index;
    }

    void dijkstra(int graph[][], int src) {

        int dist[] = new int[V];
        boolean visited[] = new boolean[V];

        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < V; v++) {

                if (!visited[v]
                        && graph[u][v] != 0
                        && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("\nShortest Distances\n");

        System.out.println("Emergency → Emergency = " + dist[0]);
        System.out.println("Emergency → Ward = " + dist[1]);
        System.out.println("Emergency → ICU = " + dist[2]);
        System.out.println("Emergency → OT = " + dist[3]);
    }

    public static void main(String[] args) {

        int graph[][] = {
                {0, 4, 2, 0},
                {4, 0, 1, 5},
                {2, 1, 0, 8},
                {0, 5, 8, 0}
        };

        System.out.println("\nHospital Department Network\n");

        System.out.println("      (4)");
        System.out.println(" ICU ------- Ward");
        System.out.println("   \\         |");
        System.out.println(" (2)\\        |(5)");
        System.out.println("     \\       |");
        System.out.println(" Emergency---OT");
        System.out.println("       (1)");

        Dijkstra d = new Dijkstra();
        d.dijkstra(graph, 0);
    }
}