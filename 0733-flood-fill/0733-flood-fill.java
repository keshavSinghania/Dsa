class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color) return image;
        dfs(image, sr, sc, color, image[sr][sc]);
        return image;
    }

    public void dfs(int[][] image, int sr, int sc, int color, int pixel){
        //change the color of current pixel
        image[sr][sc] = color;

        //top
        if(sr - 1 >= 0 && image[sr - 1][sc] == pixel){
            dfs(image, sr - 1, sc, color, pixel);
        }
        //down
        if(sr + 1 < image.length && image[sr + 1][sc] == pixel){
            dfs(image, sr + 1, sc, color, pixel);
        }
        if(sc - 1 >= 0 && image[sr][sc - 1] == pixel){
            dfs(image, sr, sc - 1, color, pixel);
        }
        if(sc + 1 < image[sr].length && image[sr][sc + 1] == pixel){
            dfs(image, sr, sc + 1, color, pixel);
        }
    }
}