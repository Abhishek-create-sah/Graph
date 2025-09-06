import java.util.* ;

public class bipartiteG {
  // graph color => Acyclic , even cycle
  static class edge{
    int src ;
    int dest ;
    int wt ;

    edge(int s , int d ,int w) {
      this.src = s ;
      this.dest = d;
      this.wt = w ;
    }
  }

  static void createGraph(ArrayList<edge> graph[]) {
    for(int i = 0; i < graph.length; i++){
      graph[i] = new ArrayList<>() ;
    }
   }
    
    public static boolean IsBipartite(ArrayList<edge> graph[]) {
      int col[] = new int[graph.length];
      for(int i = 0 ; i < col.length ;i++){
        col[i] = -1 ;
      }
      Queue<Integer> q = new LinkedList<>() ;
      for (int i = 0; i < graph.length; i++) {
        if (col[i] == -1) {
          q.add(i) ;
          col[i] = 0;
          while (!q.isEmpty()) {
            int curr = q.remove() ;
            for (int j = 0; j < graph[curr].size(); j++) {
              edge e = graph[curr].get(j) ;
              if (col[e.dest]  == -1) {
                int nextCol = col[curr] == 0 ? 1 : 0 ;
                col[e.dest] = nextCol ;
                q.add(e.dest);
              } else if(col[e.dest] == col[curr]) {
                return false ;
              }
            }
            
          }
        }
      }
      return true ;
    }

  
  public static void main(String[] args) {
     int V = 5 ;
    @SuppressWarnings("unchecked")


    ArrayList<edge> graph[] = new ArrayList[V] ;
    createGraph(graph);
    graph[0].add(new edge(0, 1, 1));
    graph[0].add(new edge(0, 4, 1));
    graph[1].add(new edge(1, 0, 1));
    graph[1].add(new edge(1, 2, 1));
    graph[2].add(new edge(2, 1, 1));
    graph[2].add(new edge(2, 3, 1));
    graph[3].add(new edge(3, 2, 1));
    graph[3].add(new edge(3, 4, 1));

    System.out.println(IsBipartite(graph));
  }
}
