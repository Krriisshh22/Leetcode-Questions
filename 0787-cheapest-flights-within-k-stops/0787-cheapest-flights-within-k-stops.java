class Solution {
    static class Edge {
        int src, dest, cost;
        public Edge(int s, int d, int c){
            this.src = s;
            this.dest =d;
            this.cost = c;
        }
    }

    public static void createGraph(int flights[][], ArrayList<Edge> graph[]){
        for (int i =0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        for (int i =0; i<flights.length; i++){
            int src = flights[i][0];
            int dest = flights[i][1];
            int cost = flights[i][2];
            graph[src].add(new Edge(src, dest, cost));
        }
    }

    static class Info{
        int dest, cost, stop;
        public Info(int d, int c, int s){
            this.dest = d;
            this.cost = c;
            this.stop = s;
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<Edge> graph[] = new ArrayList[n];
        createGraph(flights, graph);

        Queue<Info> q = new LinkedList<>();
        int cost[] = new int[graph.length];

        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[src] = 0;

        q.add(new Info (src, 0, 0));

        while (!q.isEmpty()){
            Info curr = q.remove();
            if (curr.stop > k)
                break;

            for (Edge e : graph[curr.dest]){
                int wt = e.cost;
                int v = e.dest;

                if (curr.cost + wt < cost[v] && curr.stop <= k){
                    cost[v] = curr.cost + wt;
                    q.add (new Info(v, cost[v], curr.stop+1));
                }
            }
        }
        if (cost[dst] == Integer.MAX_VALUE)
            return -1;
        else
            return cost[dst];
    }
}