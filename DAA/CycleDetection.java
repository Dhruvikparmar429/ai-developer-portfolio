import java.util.*;

public class CycleDetection {
  static boolean dfs(int u, int par, boolean[] vis,
                     List<List<Integer>> adj) {
    vis[u] = true;
    for (int v : adj.get(u)) {
      if (!vis[v]) {
        if (dfs(v, u, vis, adj)) return true;
      } else if (v != par) return true;
    }
    return false;
  }
  public static boolean hasCycle(int V, List<List<Integer>> adj) {
    boolean[] vis = new boolean[V];
    for (int i = 0; i < V; i++)
      if (!vis[i] && dfs(i, -1, vis, adj)) return true;
    return false;
  }
  public static void main(String[] a) {
    int V = 4;
    List<List<Integer>> adj = new ArrayList<>();
    for(int i=0;i<V;i++) adj.add(new ArrayList<>());
    adj.get(0).addAll(Arrays.asList(1,2));
    adj.get(1).addAll(Arrays.asList(0,2));
    adj.get(2).addAll(Arrays.asList(0,1));
    System.out.println("Graph has cycle: " + hasCycle(V, adj));
  }
}
