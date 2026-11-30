class Solution {
    public boolean isAnagram(String s, String t) {
        if(Arrays.equals(countC(s),countC(t))) return true;

        return false;
    }
    public int[] countC(String s) {
        int[]count = new int[26];
        for(int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        return count;
    }
}

