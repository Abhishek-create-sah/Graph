import java.util.* ;

public class kahnAlgo {
  static class edge {
    int src ;
    int dest ;

    edge(int s , int d) {
      this.src = s ;
      this.dest = d ;
    }
  }

  public static void CalIndeg(ArrayList<edge>graph[] , int indeg[]) {
    for (int i = 0; i < graph.length; i++) {
      int v = i ;
      for (int j = 0; j < graph[v].size(); j++) {
        edge e = graph[v].get(j) ;
        indeg[e.dest]++ ;
      }
    }
  }

  public static void topSort(ArrayList<edge>[]graph) {
    int indeg[] = new int[graph.length] ;
    CalIndeg(graph, indeg);
    Queue<Integer> q = new LinkedList<>() ;

    for(int i = 0 ; i < indeg.length ; i++) {
      if (indeg[i] == 0) {
        q.add(i) ;
      }
    }

    while (!q.isEmpty()) {
      int curr = q.remove() ;
      System.out.print(curr + " " );
      
      for (int i = 0; i < graph[curr].size(); i++) {
        edge e = graph[curr].get(i) ;
        indeg[e.dest]-- ;
        if (indeg[e.dest] == 0) {
          q.add(e.dest) ;
        }
      }
    }
    System.out.println();
  }

  public static void createGraph(ArrayList<edge>[] garph){
  for (int i = 0; i < garph.length; i++) {
    garph[i] = new ArrayList<>() ;
  }
  garph[5].add(new edge(5, 0)) ;
  garph[5].add(new edge(5, 2)) ;
  garph[4].add(new edge(4, 0)) ;
  garph[4].add(new edge(4, 1)) ;
  garph[2].add(new edge(2, 3)) ;
  garph[3].add(new edge(3, 1)) ;
}
public static void main(String[] args) {
    int V = 6 ;
    @SuppressWarnings("unchecked")

    ArrayList<edge> graph[] = new ArrayList[V] ;
    createGraph(graph);
    topSort(graph);
}
  
}