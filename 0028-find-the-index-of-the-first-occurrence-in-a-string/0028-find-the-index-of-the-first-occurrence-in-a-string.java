class Solution {
    public int strStr(String haystack, String needle) {
        int s1=haystack.length();
        int s2=needle.length();
        if(s1<s2){
            return -1;
        }
        for(int i=0; i<=s1-s2; i++){
            for(int j=0; j<s2; j++){
                if(haystack.charAt(i+j)!=needle.charAt(j)){
                    break;
                }
                if(j==s2-1){
                    return i;
                }
            }
        }
        return -1;
    }
}