class Solution {

    public String encode(List<String> strs) {
        String rs;
        StringBuilder word = new StringBuilder();
        for(int i = 0; i < strs.size(); i++) {
            int length = strs.get(i).length();
            word.append(String.valueOf(length)).append("#");
            word.append(strs.get(i));
        }
        return rs = word.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        int positionIndex = 0;
        while(positionIndex < str.length()) {
            int delimiterIndex =str.indexOf("#", positionIndex);
            String part = str.substring(positionIndex, delimiterIndex);
            int length = Integer.valueOf(part);
            int start = delimiterIndex + 1;
            int end = start + length;
            String word = str.substring(start, end);
            positionIndex = end;
            decoded.add(word);
        }
        return decoded;
    }
}
