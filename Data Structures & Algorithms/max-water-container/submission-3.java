class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int rs = 0;

        while (l < r) {
            int a = Math.min(heights[l], heights[r]) * (r - l);

            rs = Math.max(rs, a);
            if(heights[l] <= heights[r]) {
                l++;
            } else {
                r--;
            }
        }
        return rs;
    }
}
