class Solution {
    public int maxScore(int[] cp, int k) {
        int maxsum=0;
        int l=0;
        int r=0;
        for(int i=0;i<k;i++){
            l+=cp[i];
        }
        maxsum=l;
        int rightid=cp.length-1;
        for(int i=k-1;i>=0;i--){
            l=l-cp[i];
            r=r+cp[rightid];
            rightid--;
            maxsum=Math.max(maxsum,l+r);
            System.out.println("left is "+l +" right is " +r +" and maxsum is "+ maxsum);
        }
        return maxsum;
    }
}