class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String x = "";
        for(int i = 0;i < words.length;i++) {
            x += words[i];
            if(x.equals(s)) return true;
        }
        return false;
    }
}