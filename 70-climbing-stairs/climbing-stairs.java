class Solution {
    public int climb(int n,int a,int b){
        if(n==0) return b;
        return climb(n-1,b,a+b);
    }
    public int climbStairs(int n) {
        return climb(n,0,1);
    }
}