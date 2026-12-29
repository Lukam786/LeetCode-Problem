class Solution {
    public int calculate(String s) {
        Stack<Integer>st=new Stack<>();
        int num=0;
        int sign=1;
        int result=0;
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                num=num*10+(s.charAt(i)-'0');
            }
            else if(ch=='+'){
              result=result+(num*sign);
              num=0;
              sign=1;
            }
            else if(ch=='-'){
              result=result+(num*sign);
              num=0;
              sign=-1;
            }
            else if(ch=='('){
               st.push(result);
               st.push(sign);
               num=0;
               result=0;
               sign=1;
            }
            else if(ch==')'){
             result=result+(num*sign);
             num=0;
             int stackSign=st.pop();
             int stackResult=st.pop();
             result=result*stackSign;
             result=result+stackResult;
            }
        }
        result=result+(num*sign);
        return result;
    }
}