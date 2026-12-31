class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();
        int minimumWindow=Integer.MAX_VALUE;
        int countRequired=t.length();
        int left=0;
        int start=0;
        for(int i=0; i<t.length(); i++){
            char ch=t.charAt(i);
          map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int right=0; right<s.length(); right++){
            char ch=s.charAt(right);
            if(map.containsKey(ch)){
                if(map.get(ch)>0){
                    countRequired--;
                }
                map.put(ch,map.get(ch)-1);
            }
            while(countRequired==0){
                if(right-left+1<minimumWindow){
                    minimumWindow=right-left+1;
                    start=left;
                }
                char leftChar=s.charAt(left);
                if(map.containsKey(leftChar)){
                    map.put(leftChar,map.get(leftChar)+1);
                    if(map.get(leftChar)>0){
                        countRequired++;
                    }
                }
                left++;
            }
        }
        if(minimumWindow==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+minimumWindow);
    }
}