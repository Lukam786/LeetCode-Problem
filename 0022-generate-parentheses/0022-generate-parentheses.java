class Solution {
    public void Recursion(int open, int close,String str,int n,List<String> result){
        if(open==n && close==n){
            result.add(str);
            return;
        }
        if(open<n){
            Recursion(open+1,close,str+"(",n,result);
        }
        if(close<open){
            Recursion(open,close+1,str+")",n,result);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> result=new ArrayList<>();
        Recursion(0,0,"",n,result);
        return result;
    }
}