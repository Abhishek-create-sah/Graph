import java.util.ArrayList;
import java.util.PriorityQueue;

public class dijks {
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

  static void createGraph(ArrayList<edge> graph[]){
    for (int i = 0; i < graph.length; i++) {
      graph[i] = new ArrayList<>() ;
    }
    graph[0].add(new edge(0, 1, 2));
    graph[0].add(new edge(0, 2, 4));

    graph[1].add(new edge(1, 2, 1));
    graph[1].add(new edge(1, 3, 7));

    graph[2].add(new edge(2, 4, 3));

    graph[3].add(new edge(3, 5, 1));

    graph[4].add(new edge(4, 3, 2));
    graph[4].add(new edge(4, 5, 5));

  }

  static class Pair implements Comparable<Pair> {
    int n ;
    int path ;

    public Pair(int n , int path){
      this.n = n ;
      this.path = path ;
    }
    @Override 
    public int compareTo(Pair p2) {
      return this.path - p2.path ;
    }
  }

  public static void dijkstra(ArrayList<edge> graph[],int src ) {
    int dist[] = new int[graph.length];

    for (int i = 0; i < graph.length; i++) {
      if (i != src) {
        dist[i] = Integer.MAX_VALUE ;
      }
    }
    boolean vis[] = new boolean[graph.length] ;
    PriorityQueue<Pair> pq = new PriorityQueue<>() ;
    pq.add(new Pair(src,0)) ;

    while (!pq.isEmpty()) {
      Pair curr = pq.remove() ;
      if (!vis[curr.n]) {
        vis[curr.n] = true ;
        for (int i = 0; i < graph[curr.n].size(); i++) {
          edge e = graph[curr.n].get(i) ;
          int u = e.src ;
          int v = e.dest ;
          int wt = e.wt ;

          if (dist[u] + wt < dist[v]) {
            dist[v] = dist[u] + wt ;
            pq.add(new Pair(v, dist[v])) ;
          }
        }
      }
    }
    for (int i = 0; i < dist.length; i++) {
      System.out.print(dist[i] + " ");
    }
    System.out.println();
  } 
  public static void main(String[] args) {
    int V = 6 ;
    int src = 0 ;
    @SuppressWarnings("unchecked")

    ArrayList<edge> graph[] = new ArrayList[V] ;
    createGraph(graph);
    dijkstra(graph, src);
  }
}
