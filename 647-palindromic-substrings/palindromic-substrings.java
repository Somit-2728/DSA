class Solution {
    public int countSubstrings(String s) {
        int count =0;
        for(int i=0; i< s.length();i++){
            for(int j=i; j<s.length();j++){
                if(isPalindrome(s.substring(i,j+1))){
                    count++;
                }
            }
        }
        return count;
    }

    public boolean isPalindrome(String j){
        int l=0;
        int r= j.length()-1;
        while(l < r){
            if(j.charAt(l) != j.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}