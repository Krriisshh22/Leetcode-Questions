class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        List<List<Integer>> graph = new ArrayList<>();
        int inDeg[] = new int[numCourses];

        for (int i =0; i<numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for (int j = 0; j<prerequisites.length; j++){
            int src = prerequisites[j][1];
            int dest = prerequisites[j][0];

            graph.get(src).add(dest);
            inDeg[dest]++;
        }

        ArrayList<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for (int i =0; i<numCourses; i++){
            if (inDeg[i] == 0)
            q.add(i);
        }

        while(!q.isEmpty()){
            int curr = q.remove();
            ans.add(curr);

            for (int i=0; i<graph.get(curr).size(); i++){
                int neighb = graph.get(curr).get(i);
                inDeg[neighb]--;
                if (inDeg[neighb] == 0)
                q.add(graph.get(curr).get(i));
            }
        }
        if (ans.size() < numCourses)
            return new int[0];
            
        int ansArr[] = new int[ans.size()];
        for (int i =0; i<ans.size(); i++){
            ansArr[i] = ans.get(i);
        }
        return ansArr;

    }
}