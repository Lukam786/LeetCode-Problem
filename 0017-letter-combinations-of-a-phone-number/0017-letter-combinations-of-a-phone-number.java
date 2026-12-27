class Solution {
    static String[] map={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public void Recursion(String digits,int index,String curr, List<String> ans){
       if(digits.length()==index){
        ans.add(curr);
        return;
       }
       int num=digits.charAt(index)-'0';
       String letter=map[num];
       for(int j=0; j<letter.length(); j++){
         char ch=letter.charAt(j);
         Recursion(digits,index+1,curr+ch,ans);
       }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length()==0){
            return ans;
        }
        Recursion(digits,0,"",ans);
        return ans;
    }
}