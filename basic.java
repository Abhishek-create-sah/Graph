import java.util.* ;

public class basic {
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

  public static void main(String[] args) {
    int V = 5 ;
    @SuppressWarnings("unchecked")


    ArrayList<edge>[] graph = new ArrayList[V] ;
    for (int i = 0; i < V; i++) {
      graph[i] = new ArrayList<>() ;
    }

    graph[0].add(new edge(0, 1, 5));

    graph[1].add(new edge(1, 0, 5));
    graph[1].add(new edge(1, 2, 1));
    graph[1].add(new edge(1, 3, 3));

    graph[2].add(new edge(2, 1, 1));
    graph[2].add(new edge(2, 3, 1));
    graph[2].add(new edge(2, 4, 4));

    graph[3].add(new edge(3, 1, 3));
    graph[3].add(new edge(3, 2, 1));
    
    graph[4].add(new edge(4, 2, 2));
    
    for (int i = 0; i < graph[4].size(); i++) {
      edge e = graph[4].get(i);
      System.out.print(e.dest);
    }

  }
}