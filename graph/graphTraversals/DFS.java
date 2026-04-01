import java.util.*;
public class DFS {
    void dfs(ArrayList<Edge> graph[]) {
        boolean vis[] = new boolean[graph.length];

        for(int i = 0; i<graph.length; i++) {
            if(!vis[i]) {
                dfsUtil(graph,vis,i);
            }
        }
    }
    void dfsUtil(ArrayList<Edge> graph[], boolean vis[], int curr) {
        vis[curr] = true;
        System.out.println(curr);

        for(Edge e : graph[curr]) {
            if(!vis[e.dest]) {
                dfsUtil(graph,vis,e.dest);
            }
        }
    }
}
