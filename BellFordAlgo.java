import java.util.* ;
public class BellFordAlgo {
  static class edge {
    int src ;
    int dest ;
    int wt ;
    edge(int s , int d , int w) {
      this.src = s; 
      this.dest = d ;
      this.wt = w ;
    }
  }
  public static void bellmanFord(ArrayList<edge>[] graph, int src){
    int dist[] = new int[graph.length] ;
    for(int i = 0 ; i < dist.length ; i++){
      if (i != src ) {
        dist[i] = Integer.MAX_VALUE ;
      }
    }
    int V = graph.length ;
    //Algorithm => Negative wt edge

    for(int i = 0 ;i < V -1 ; i++){
      for(int j = 0 ; j < graph.length ; j++){
        for (int k = 0; k < graph[j].size(); k++) {
          edge e = graph[j].get(k) ;
          if (dist[e.src] != Integer.MAX_VALUE && dist[e.src]+ e.wt < dist[e.dest]) {
            dist[e.dest] = dist[e.src] + e.wt ;
          }
        }
      }
    }
    for(int i = 0 ; i < dist.length ; i++){
      System.out.print(dist[i] + " ");
    }
  }

  public static void createGraph(ArrayList<edge> graph[]) {
    for(int i = 0 ; i < graph.length ; i++){
      graph[i] = new ArrayList<>() ;
    }
    graph[0].add(new edge(0, 1, 2)) ;
    graph[0].add(new edge(0, 2 , 4)) ;
    graph[1].add(new edge(1, 2, -4)) ;
    graph[2].add(new edge(2, 3, 2)) ;
    graph[3].add(new edge(3, 4, 4)) ;
    graph[4].add(new edge(4, 1, -1)) ;
  }
  public static void main(String args[]){
    int V = 5 ;
    @SuppressWarnings("unchecked")
    ArrayList<edge> graph[] = new ArrayList[V] ;
    createGraph(graph);
    bellmanFord(graph, 0);

  }
}
