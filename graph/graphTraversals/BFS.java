import java.util.*;

public class BFS {
    void bfs(ArrayList<Edge> graph[]) {
        boolean vis[] = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                bfsUtil(graph, vis, i);
            }
        }
    }

    void bfsUtil(ArrayList<Edge> graph[], boolean vis[], int src) {
        Queue<Integer> q = new LinkedList<>();

        q.add(src);
        vis[src] = true;

        while (!q.isEmpty()) {
            int curr = q.remove();
            System.out.print(curr + " ");

            for (Edge e : graph[curr]) {
                if (!vis[e.dest]) {
                    q.add(e.dest);
                    vis[e.dest] = true;
                }
            }
        }
    }
}