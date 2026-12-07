class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e: edges){
            int u=e[0];
            int v=e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        Queue<Integer> q = new LinkedList<>();
        boolean[] v = new boolean[n];
        q.add(source);
        v[source]=true;

        while(!q.isEmpty()){
            int node = q.poll();
            if(node==destination) return true;
            
            for(int neigh : adj.get(node)){
                if(!v[neigh]){
                    v[neigh]=true;
                    q.add(neigh);
                }
            }
        }
        return false;

    }
}