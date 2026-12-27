class Solution {
    public boolean isDigit(char ch){
        return ch >= '0' && ch <= '9';
    }
    public int myAtoi(String s) {
        int i=0;
        int result=0;
        int sign=1;
        while(i<s.length() && s.charAt(i)==' '){
            i++;
        }
       if(i<s.length()){
        if(s.charAt(i)=='-'){
            sign=-1;
            i++;
        }
        else if(s.charAt(i)=='+'){
            i++;
        }
       }
       while(i<s.length()&& isDigit(s.charAt(i))){
        int digit=s.charAt(i)-'0';
         if(result==Integer.MAX_VALUE/10){
            if(sign==1){
                if(digit>=7){
                    return Integer.MAX_VALUE;
                }
            }
            else if(sign==-1){
                if(digit>=8){
                    return Integer.MIN_VALUE;
                }
            }
         }
         if(result>Integer.MAX_VALUE/10){
               if(sign==1){
                return Integer.MAX_VALUE;
               }
               else{
                return Integer.MIN_VALUE;
               }
         }
         result= result *10 + digit;
         i++;
       }

       return sign*result;
        
    }
}