class Solution {
    long mod = 1000000007;
    public long power(long a, long n){
        if(n == 0)
            return 1;

        long halfPower = power(a, n/2);
        long halfPowerSq = (halfPower * halfPower) % mod;

        if (n%2 != 0)
            return (a*halfPowerSq)%mod;
        else
            return halfPowerSq; 
    }
    public int countGoodNumbers(long n) {
        long p = n/2;
        long e = n-p;
        long temp = (power(5, e)*power(4, p))%mod;
        int ans = (int)(temp%mod);
        return ans;
    }
}