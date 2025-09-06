import java.util.* ;

public class tpl_sortDfs {

  static class edge {
    int src ;
    int dest ;

    edge(int s , int d){
      this.src = s ;
      this.dest = d ;
    }
  }


  public static void topSortUtil(ArrayList<edge>[] garph , int curr , boolean vis[] , Stack<Integer> s) {
    vis[curr] = true ;
    for (int i = 0; i < garph[curr].size(); i++) {
      edge e = garph[curr].get(i) ;
      if (!vis[e.dest]) {
        topSortUtil(garph, e.dest, vis, s);
      }
    }
    s.push(curr) ;
  }
  public static void topSort(ArrayList<edge>[] garph) {
    boolean vis[] = new boolean[garph.length] ;
    Stack<Integer> s = new Stack<>() ;

    for (int i = 0; i < garph.length; i++) {
      if (!vis[i]) {
        topSortUtil(garph , i ,vis , s);
    }
  }

  while(!s.isEmpty()) {
    System.out.print(s.pop() + " ");
  }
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
