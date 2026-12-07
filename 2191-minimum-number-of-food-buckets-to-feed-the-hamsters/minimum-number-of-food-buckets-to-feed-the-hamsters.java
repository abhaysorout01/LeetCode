class Solution {
    public int minimumBuckets(String hamsters) {
        int ans = 0;
        StringBuilder sb = new StringBuilder(hamsters);

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == 'H') {

                if (i > 0 && sb.charAt(i - 1) == '*') continue;
                if (i < sb.length() - 1 && sb.charAt(i + 1) == '*') continue;

                if (i < sb.length() - 1 && sb.charAt(i + 1) == '.') {
                    sb.setCharAt(i + 1, '*');
                    ans++;
                }
                else if (i > 0 && sb.charAt(i - 1) == '.') {
                    sb.setCharAt(i - 1, '*');
                    ans++;
                }
                else {
                    return -1;
                }
            }
        }
        return ans;
    }
}