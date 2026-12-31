class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<=edges.length+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int maxedge = 0;
        int maxvertrix = 0;
        for(int i=1;i<=edges.length+1;i++){
            if(adj.get(i).size()>maxedge){
                maxedge = adj.get(i).size();
                maxvertrix = i;
            }
        }
        return maxvertrix;
    }
}



// 1791. Find Center of Star Graph

//link:- https://leetcode.com/problems/find-center-of-star-graph/description/?envType=daily-question&envId=2026-12-31