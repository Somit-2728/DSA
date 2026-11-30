class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l =0;
        Map<Character, Integer> map = new HashMap<>();

        int max =0;
        for(int right=0;right<s.length();right++){
            Character ch = s.charAt(right);
            map.put(ch , map.getOrDefault(ch,0)+1);


            while(map.get(ch) >1){
                Character leftChar = s.charAt(l);
                map.put(leftChar, map.get(leftChar)-1);
                l++;
            }

            max = Math.max(max, right-l+1);
        }
        return max;
    }
}