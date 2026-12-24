class Solution {
    public String decodeString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch!=']'){
                st.push(ch);
            }
            else{
            StringBuilder sb=new StringBuilder();
            while(st.size()>0 && st.peek()!='['){
                sb.insert(0,st.pop());
            }
            String Repeat=sb.toString();
             st.pop();
             
             sb=new StringBuilder();
            while(st.size()>0 && st.peek()>='0' && st.peek()<='9'){
                    sb.insert(0,st.pop());
            }

            int count=Integer.parseInt(sb.toString());
            while(count-->0){
                for(int j=0; j<Repeat.length(); j++){
                    st.push(Repeat.charAt(j));
                }
            }
        }
        }
        StringBuilder ans=new StringBuilder();
        while(st.size()>0){
            ans.append(st.pop());
        }
        ans.reverse();
        return ans.toString();
    }
}