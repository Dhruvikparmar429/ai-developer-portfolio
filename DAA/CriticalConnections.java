import java.util.*;
public class CriticalConnections {
  int timer = 0;
  List<List<Integer>> result = new ArrayList<>();
  void dfs(int u, int par, int[] disc, int[] low,
           boolean[] vis, List<List<Integer>> adj) {
    vis[u] = true; disc[u] = low[u] = timer++;
    for (int v : adj.get(u)) {
      if (!vis[v]) {
        dfs(v, u, disc, low, vis, adj);
        low[u] = Math.min(low[u], low[v]);
        if (low[v] > disc[u])
          result.add(Arrays.asList(u, v));
      } else if (v != par)
        low[u] = Math.min(low[u], disc[v]);
    }
  }
  public List<List<Integer>> criticalConnections(
      int n, List<List<Integer>> conns) {
    List<List<Integer>> adj = new ArrayList<>();
    for(int i=0;i<n;i++) adj.add(new ArrayList<>());
    for(List<Integer> c : conns) {
      adj.get(c.get(0)).add(c.get(1));
      adj.get(c.get(1)).add(c.get(0));
    }
    int[] disc=new int[n], low=new int[n];
    boolean[] vis=new boolean[n];
    for(int i=0;i<n;i++) if(!vis[i]) dfs(i,-1,disc,low,vis,adj);
    return result;
  }
  public static void main(String[] args) {
    CriticalConnections cc = new CriticalConnections();
    List<List<Integer>> conn = Arrays.asList(
      Arrays.asList(0,1),Arrays.asList(1,2),
      Arrays.asList(2,0),Arrays.asList(1,3));
    System.out.println(cc.criticalConnections(4, conn));
  }
}
