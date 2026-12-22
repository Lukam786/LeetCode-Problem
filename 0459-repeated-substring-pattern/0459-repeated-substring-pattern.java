class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n=s.length();
        for(int i=n/2; i>=1; i--){
            if(n%i==0){
                int time=n/i;
                String Pattern=s.substring(0,i);
                StringBuilder newstr=new StringBuilder();
                while(time-->0){
                   newstr.append(Pattern);
                }
                if(newstr.toString().equals(s)){
                    return true;
                }
            }
        }
        return false;
    }
}