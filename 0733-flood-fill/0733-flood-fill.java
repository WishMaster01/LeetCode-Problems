class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];

        if (original == color) {
            return image;
        }

        dfs(image, sr, sc, original, color);

        return image;
    }

    private void dfs(int[][] image, int row, int col, int original, int color) {
        int n = image.length;
        int m = image[0].length;

        if (row < 0 || row >= n 
            || col < 0 || col >= m ||
            image[row][col] != original
        ) {
            return;
        }

        image[row][col] = color;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {
            int nr = row + dr[i];
            int nc = col + dc[i];

            dfs(image, nr, nc, original, color);
        }
    }
}