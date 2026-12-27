class Solution {
    public boolean isPallindrone(int left, int right,String s){
         while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
         }
         return true;
    }
    public void RecBactrac(int index,List<String> ans,List<List<String>> result, String s){
        if(index==s.length()){
            result.add(new ArrayList<>(ans));
            return;
        }
        for(int i=index; i<s.length(); i++){
            if(isPallindrone(index,i,s)){
                String subString=s.substring(index,i+1);
                ans.add(subString);
                RecBactrac(i+1,ans,result,s);
                ans.remove(ans.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> result=new ArrayList<>();
        List<String> ans=new ArrayList<>();
        RecBactrac(0,ans,result,s);
        return result;
    }
}