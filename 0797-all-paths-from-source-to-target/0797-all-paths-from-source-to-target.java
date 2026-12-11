class Solution {
    public void path(int graph[][], int curr, int dest,List<List<Integer>> ans,  ArrayList<Integer> p){
        if (curr == dest){
            ans.add(new ArrayList<>(p));
            return;
        }

        for (int i =0; i<graph[curr].length; i++){
            p.add(graph[curr][i]);
            path(graph, graph[curr][i], dest, ans, p);
            p.remove(p.size()-1);
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> p = new ArrayList<>();
        p.add(0);

        path(graph, 0, graph.length-1, ans, p);

        return ans;
    }
}