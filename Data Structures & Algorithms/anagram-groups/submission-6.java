class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> res = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            // When using character frequency arrays as keys, you must convert them to an immutable
            // type (like a tuple in Python or a string in other languages). Lists and arrays are
            // mutable and cannot be used as dictionary keys directly.
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            res.putIfAbsent(key, new ArrayList<>());
            res.get(key).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
