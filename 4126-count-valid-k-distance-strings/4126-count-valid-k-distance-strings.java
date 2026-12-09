class Solution {
    public int countValidStrings(int n, int k) {
        int mod=1000000007;

        long prod=1;
        int c=n-k;
        while(k>0){
            prod=(prod*26)%mod;
            k--;
        }

        while(c>0){
            prod=(prod*25)%mod;
            c--;
        }
        return (int)prod;
    }
}