class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> str = new HashSet<>();
        for(int num : nums) {
            str.add(num);

        }
        int rs = 0;

        for(int num : str) {
            // Neu la mot phan dut le rieng thi moi kiem 1 2 3 5 6 7 8 9
            if(!str.contains(num - 1)) {
                int len = 1;
                while(str.contains(num + len)) {
                    len++;
                }
                rs = Math.max(rs, len);
            }
        }
        return rs;
    }
}
