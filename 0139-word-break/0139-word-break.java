class Solution {
    int[] dp;
    public boolean wordBreak(String s, List<String> wordDict) {
        dp = new int[s.length()];
        return help(0, s, wordDict);
    }

    public boolean help(int st, String s, List<String> word) {

        if(st == s.length()) return true;
        if(dp[st] != 0) return dp[st] == 1;
        for(int i = st; i < s.length(); i++) {
            String t = s.substring(st, i + 1);
            if(word.contains(t)) {
                if(help(i + 1, s, word)) {
                    dp[st] = 1;
                    return true;
                }
            }
        }
        dp[st] = -1;
        return false;
    }
}