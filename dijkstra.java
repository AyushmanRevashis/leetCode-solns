public class dijkstra {
    class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public class Pair{
        int node;
        int dist;
        Pair(int node,int dist){
            this.node= node;
            this.dist= dist;
        }
    }

    public  static int [] Dijkstra(List<List<Edge>>graph,int start){
        int n= graph.size();
        int []dist= new int[n];
        Arrays.fill( dist,Integer.MAX_VALUE);
        dist[start]= 0;
        PriorityQueue<Pair>pq= new PriorityQueue<>(
            (a,b)-> Integer.compare(a.dist, b.dist);
        );
        pq.add(new Pair(start,0));
        while(pq.size()>0){
            Pair top= pq.remove();
            for(Pair p:graph.get(top.node)){
               int totalDist= top.dist+ p.dist;
               if(dist[p.dist]>totalDist){
                dist[p.node]= totalDist;
                pq.add(new Pair(p.node,totalDist));
               }
            }
        }
        return dist;
    }
}
