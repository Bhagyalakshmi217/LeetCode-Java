
class Solution {
    public int maximalRectangle(char[][] mat) {

        if (mat == null || mat.length == 0 || mat[0].length == 0) {
            return 0;
        }

        int n = mat.length;
        int m = mat[0].length;

        int[] heights = new int[m];
        int maxArea = 0;

        // Process each row
        for (int i = 0; i < n; i++) {

            // Update histogram heights
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            // Find largest rectangle in this histogram
            maxArea = Math.max(maxArea, largestHistogram(heights));
        }

        return maxArea;
    }

    private int largestHistogram(int[] heights) {

        Deque<Integer> st = new ArrayDeque<>();
        int maxArea = 0;
        int m = heights.length;

        for (int i = 0; i <= m; i++) {

            int curr = (i == m) ? 0 : heights[i];

            while (!st.isEmpty() && heights[st.peek()] > curr) {

                int height = heights[st.pop()];

                int left = st.isEmpty() ? -1 : st.peek();

                int width = i - left - 1;

                int area = height * width;

                maxArea = Math.max(maxArea, area);
            }

            if (i < m) {
                st.push(i);
            }
        }

        return maxArea;
    }
}
