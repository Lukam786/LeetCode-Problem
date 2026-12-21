class Solution {
    public boolean isAlphaNumber(char c){
        return (c>='a' && c<='z')|| (c>='0' && c<='9')|| (c>='A'&& c<='Z');
    }
    public boolean isPalindrome(String s) {
        int n=s.length();
        int i=0;
        int j=n-1;
        while(i<j){
            char c1=s.charAt(i);
            char c2=s.charAt(j);
            if(!isAlphaNumber(c1)){
                i++;
                continue;
            }
             if(!isAlphaNumber(c2)){
                j--;
                continue;
            }

            if(Character.toLowerCase(c1)!=Character.toLowerCase(c2)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}