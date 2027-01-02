class Solution {
    public int numIslands(char[][] grid) {
        int V = grid.length;
        int[][] visited = new int[grid.length][grid[0].length];
        int islandsCount = 0;

        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[row].length; col++){
                if(grid[row][col] != '0' && visited[row][col] != 1){
                    islandsCount++;
                    dfs(grid, visited, row, col);
                }
            }
        }
        return islandsCount;
    }
    public void dfs(char[][] grid, int[][] visited, int row, int col){
        //add current land as visited and in same island
        visited[row][col] = 1;

        //explore all the possible way from the curren island
        // there could be 4 directions
        
        // TOP
        if(row - 1 >= 0){
           if(grid[row - 1][col] == '1'){
            if(visited[row - 1][col] != 1){
                dfs(grid, visited, row - 1, col);
            }
           }
        }
        //DOWN
        if(row + 1 < grid.length){
            if(grid[row + 1][col] == '1'){
                if(visited[row + 1][col] != 1){
                    dfs(grid, visited, row + 1, col);
                }
            }
        }

        //LEFT
        if(col + 1 < grid[row].length){
            if(grid[row][col + 1] == '1' && visited[row][col + 1] != 1){
                dfs(grid, visited, row, col + 1);
            }
        }

        //RIGHT
        if(col - 1 >= 0){
            if(grid[row][col - 1] == '1' && visited[row][col - 1] != 1){
                dfs(grid, visited, row, col - 1);
            }
        }
    }
}