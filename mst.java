import java.util.* ;
public class mst {
  static class edge {
    int scr ;
    int dest ;
    int wt  ;
    edge(int s , int d , int w){
      this.scr = s;
      this.dest = d ;
      this.wt = w ;
    }
  }

  static class pair implements Comparable<pair> {
    int v ;
    int cost ;

    public pair(int v , int c){
      this.v = v ;
      this.cost = c ;
    }

    @Override
    public int compareTo(pair p2){
      return this.cost - p2.cost ;
    }
  }

  public static void prisms(ArrayList<edge> graph[]) {
    boolean vis[] = new boolean[graph.length] ;
    PriorityQueue<pair> pq = new PriorityQueue<>() ;
    pq.add(new pair(0, 0)) ;
    int finalCost = 0 ;

    while (!pq.isEmpty()) {
      pair curr = pq.remove() ;
      if (!vis[curr.v]) {
        vis[curr.v] = true ;
        finalCost += curr.cost ;
        System.out.println(curr.cost);
        for (int i = 0; i < graph[curr.v].size(); i++) {
          edge e = graph[curr.v].get(i) ;
          pq.add(new pair(e.dest, e.wt)) ;
        }
      }
    }
    System.out.println("MST(minimum cost) of graph : " + finalCost);
  }

  static void createGraph(ArrayList<edge> graph[]) {
    for (int i = 0 ; i < graph.length; i++) {
      graph[i] = new ArrayList<>() ;
    }
    graph[0].add(new edge(0, 1, 10)) ;
    graph[0].add(new edge(0, 2, 15)) ;
    graph[0].add(new edge(0, 3, 30)) ;

    graph[1].add(new edge(1, 0, 10)) ;
    graph[1].add(new edge(1, 3, 40)) ;

    graph[3].add(new edge(3, 1, 40)) ;
    graph[3].add(new edge(3, 0, 30)) ;
    graph[3].add(new edge(3, 2, 50)) ;

    graph[2].add(new edge(2, 0, 15)) ;
    graph[2].add(new edge(2, 3, 50)) ;
  }

  public static void main(String[] args) {
    int V = 4 ;
    @SuppressWarnings("unchecked") 
    ArrayList<edge> graph[] = new ArrayList[V] ;
    createGraph(graph);
    prisms(graph);
  }
}
