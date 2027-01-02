class Solution {
    public int findCircleNum(int[][] isConnected) {
        int V = isConnected.length;
        int ans = 0;
        int[] isVisited = new int[V];

        for(int i = 0; i < V; i++){
            if(isVisited[i] == 0){
                ans++;
                explore(isConnected, isVisited, i, -1);
            }
        }
        return ans;
    }

    //function to explore path using dfs and marking visited as visited
    public void explore(int[][] isConnected, int[] isVisited, int curr, int parent){
        isVisited[curr] = 1;
        for(int i = 0; i < isConnected[curr].length; i++){
            int canGo = isConnected[curr][i];
            if(canGo == 1){
                if(isVisited[i] == 1 || curr == i) continue;
                explore(isConnected, isVisited, i, curr);
            }
        }
    }
}