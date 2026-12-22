class Solution {
    public int memo(int index, String s, int dp[]){
        if(index < 0) return 1;
        if(dp[index] != -1) return dp[index];

        int ways = 0;
        if(s.charAt(index) != '0'){
            ways+=memo(index-1, s, dp);
        }

        if(index-1 >= 0){
            int twoDigitNum = (s.charAt(index-1)-'0') * 10 + s.charAt(index)-'0';
            if(twoDigitNum>= 10 && twoDigitNum<=26){
                ways+=memo(index-2, s, dp);
            }
        }
        return dp[index] = ways;
    }
    public int numDecodings(String s) {
        int n = s.length();
        int dp[] = new int[n];
        Arrays.fill(dp, -1);
        return memo(n-1, s, dp);
    }
}