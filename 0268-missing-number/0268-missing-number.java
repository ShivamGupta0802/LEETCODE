class Solution {
    public int missingNumber(int[] n) {
        int le = n.length;
        int expsum = le*(le+1)/2;
        int gvnsm = 0;
        int miss = 0;
        for(int i:n){
            gvnsm += i;
        }
        miss = expsum-gvnsm;
        return miss;
    }
}