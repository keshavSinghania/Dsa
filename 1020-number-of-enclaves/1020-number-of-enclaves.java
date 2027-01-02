class Solution {
    public class Info {
        int count;
        boolean touched;

        Info() {
            count = 0;
            touched = false;
        }
    }

    public int numEnclaves(int[][] grid) {
        int ans = 0;
        int[][] visited = new int[grid.length][grid[0].length];

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                int curr = grid[row][col];
                if (visited[row][col] != 1 && grid[row][col] == 1) {
                    Info info = dfs(grid, visited, row, col);
                    if (!info.touched) {
                        ans += info.count;
                    }
                }
            }
        }

        return ans;

    }

    //function to perform dfs
    public Info dfs(int[][] grid, int[][] visited, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) {
            return new Info();
        }

        if (grid[row][col] == 0 || visited[row][col] == 1 ) {
            return new Info();
        }

        Info info = new Info();
        visited[row][col] = 1;
        info.count++;

        if(row == 0 || row == grid.length - 1 ||
            col == 0 || col == grid[0].length - 1) {
            info.touched = true;
        }

        //check all the direction 
        Info info1 = dfs(grid, visited, row + 1, col);
        Info info2 = dfs(grid, visited, row - 1, col);
        Info info3 = dfs(grid, visited, row, col + 1);
        Info info4 = dfs(grid, visited, row, col - 1);

        info.count += info1.count + info2.count + info3.count + info4.count;
        info.touched = info1.touched || info2.touched || info3.touched || info4.touched | info.touched;
        return info;
    }
}