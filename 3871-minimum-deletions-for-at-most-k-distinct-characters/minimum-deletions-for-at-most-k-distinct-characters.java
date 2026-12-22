class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int x = 0;
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
            if(freq[c - 'a'] == 1) x++;
        }
        int ans = 0;
        int i = 0;
        Arrays.sort(freq);
        while(x > k) {
            if(freq[i] > 0) {
                ans += freq[i];
                x--;
            }
            i++;
        }
        return ans;
    }
}