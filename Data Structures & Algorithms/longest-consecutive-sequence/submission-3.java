class Solution {
    public int longestConsecutive(int[] nums) {
        //Check length = 0
        if(nums.length == 0) {
            return 0;
        }
        //Sort
        Arrays.sort(nums);
        int rs = 0, cur = nums[0], streak = 0, i = 0;

        while (i < nums.length) {
            //reset cur to next int
            if(cur != nums[i]) {
                cur = nums[i];
                streak = 0;
            }
            //count streak when valid
            while(i < nums.length && nums[i] == cur) {
                i++;
            }
            streak++;
            cur++;
            rs = Math.max(rs, streak);

        }
        return rs;
    }

}
