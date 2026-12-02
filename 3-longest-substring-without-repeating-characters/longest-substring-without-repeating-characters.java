class Solution {
    public int lengthOfLongestSubstring(String s) {
        // Map<Character,Integer> m = new HashMap<>();
        int[] m = new int[256];
        Arrays.fill(m,-1);
        int maxlen=0;
        int left=0;
        for(int right=0;right<s.length();right++){
            char c=s.charAt(right);

            if(m[c]==-1){
                m[c]=right;
            }
            else{
                while(left<=m[c]){
                    left++;
                }
            }
            m[c]=right;
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}