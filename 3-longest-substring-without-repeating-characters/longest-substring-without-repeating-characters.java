class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> m = new HashMap<>();
        int maxlen=0;
        int left=0;
        for(int right=0;right<s.length();right++){
            char c=s.charAt(right);

            if(!m.containsKey(c)){
                m.put(c,right);
            }
            else{
                while(left<=m.get(c)){
                    left++;
                }
            }
            m.put(c,right);
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}