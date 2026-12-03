class Solution {
    public double myPow(double x, int n) {
        long N = n;
        return solve(x,N);
    }
    public double solve(double x, long power){
        if(power==0){
            return 1;
        }
        if(power<0){
            return (1/solve(x,-power));
        }
        double half = solve(x,power/2);
        
        double res = 0;
        if(power%2==0){
            res = half*half;
        }
        else{
            res = half*half*x;
        }
        return res;
    }
}