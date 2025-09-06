import java.util.* ;
public class detect_cycle {
  static class edge{
    int src ;
    int dest ;
    int wt ;
  
    edge(int s , int d , int w) {
      this.src = s;
      this.dest = d;
      this.wt = w ;
    }
  }

  static void createGraph(ArrayList<edge> graph[]) {
    for(int i = 0; i < graph.length; i++){
      graph[i] = new ArrayList<>() ;
    }
  }

  public static boolean detectCycle(ArrayList<edge> graph[]){
    boolean vis[] = new boolean[graph.length] ;
    for (int i = 0; i < graph.length; i++) {
      if (!vis[i]) {
        if (detectCycleUtil(graph,vis,i,-1)) {
          return true ;
        }
      }
    }
    return false ;
  }

  public static boolean detectCycleUtil(ArrayList<edge> graph[], boolean vis[], int curr , int par){
    vis[curr] = true ;
    for(int i = 0 ; i<graph[curr].size();i++){
      edge e = graph[curr].get(i);
      if (!vis[e.dest]) {
        if (detectCycleUtil(graph, vis, e.dest, curr)) {
          return true ;
        }
      }  else if(vis[e.dest] && e.dest != par) {
          return true ;
        }
    }
    return false ;
  }

  public static void main(String[] args) {
     int V = 4 ;
    @SuppressWarnings("unchecked")


    ArrayList<edge> graph[] = new ArrayList[V] ;
    createGraph(graph);
    graph[0].add(new edge(0, 1, 1));
    graph[0].add(new edge(0, 3, 1));
    graph[1].add(new edge(1, 0, 1));
    graph[1].add(new edge(1, 2, 1));
    graph[2].add(new edge(2, 1, 1));
    graph[2].add(new edge(2, 3, 1));
    graph[3].add(new edge(3, 2, 1));
    graph[3].add(new edge(3, 0, 1));

    // graph[0].add(new edge(0, 1, 1));
    // graph[0].add(new edge(0, 2, 1));

    // graph[1].add(new edge(1, 0, 1));
    // graph[1].add(new edge(1, 3, 1));

    // graph[2].add(new edge(2, 0, 1));
    // graph[2].add(new edge(2, 4, 1));

    // graph[3].add(new edge(3, 1, 1));
    // graph[3].add(new edge(3, 4, 1));
    // graph[3].add(new edge(3, 5, 1));

    // graph[4].add(new edge(4, 2, 1));
    // graph[4].add(new edge(4, 3, 1));
    // graph[4].add(new edge(4, 5, 1));

    // graph[5].add(new edge(5, 3, 1));
    // graph[5].add(new edge(5, 4, 1));
    // graph[5].add(new edge(5, 6, 1));

    // graph[6].add(new edge(6, 5, 1));

    System.out.println(detectCycle(graph)); 

  }

}