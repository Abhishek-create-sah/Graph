import java.util.* ;

public class gtbfs {

   static class edge {
    int src ;
    int dest ;
    int wt ;

    public edge(int src , int dest , int wt) {
      this.src = src ;
      this.dest = dest ;
      this.wt = wt ;
    }
  }
  public static void bfs (ArrayList<edge>[] graph) {
    boolean vis[] = new boolean[graph.length];
    for (int i = 0; i < graph.length; i++) {
      if (!vis[i]) {
        bfsUtil(graph, vis, i);
      }
    }
  }
  public static void bfsUtil(ArrayList<edge>[] graph , boolean vis[],int s) {
    Queue<Integer> q = new LinkedList<>() ;
    

    q.add(s);

    while (!q.isEmpty()) {
      int curr = q.remove() ;
      if (!vis[curr]) {
        System.out.println(curr);
        vis[curr] = true ;

        for (int i = 0; i < graph[curr].size(); i++) {
          edge e = graph[curr].get(i);
          q.add(e.dest);
        }
      }
    }
  }

  static void createGraph(ArrayList<edge> graph[]){
    for (int i = 0; i < graph.length; i++) {
      graph[i] = new ArrayList<>() ;
    }
  }

  public static void main(String[] args) {
    int V = 7 ;
    @SuppressWarnings("unchecked")


    ArrayList<edge> graph[] = new ArrayList[V] ;
    createGraph(graph);

    graph[0].add(new edge(0, 1, 1));
    graph[0].add(new edge(0, 2, 1));

    graph[1].add(new edge(1, 0, 1));
    graph[1].add(new edge(1, 3, 1));

    graph[2].add(new edge(2, 0, 1));
    graph[2].add(new edge(2, 4, 1));

    graph[3].add(new edge(3, 1, 1));
    graph[3].add(new edge(3, 4, 1));
    graph[3].add(new edge(3, 5, 1));

    graph[4].add(new edge(4, 2, 1));
    graph[4].add(new edge(4, 3, 1));
    graph[4].add(new edge(4, 5, 1));

    graph[5].add(new edge(5, 3, 1));
    graph[5].add(new edge(5, 4, 1));
    graph[5].add(new edge(5, 6, 1));

    graph[6].add(new edge(6, 5, 1));

    bfs(graph);
  }
}
