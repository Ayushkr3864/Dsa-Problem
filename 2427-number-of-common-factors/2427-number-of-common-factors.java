class Solution {
    public int commonFactors(int a, int b) {
        int smaller = Math.min(a,b);
        int ans =0;
        for(int i=1;i<=smaller;i++){
            if(a%i==0 && b%i==0){
                ans++;
            }
        }
        return ans;
    }
}