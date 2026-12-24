class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n=s1.length();
        int m=s2.length();
        if(n>m){
            return false;
        }
        char[] arr=s1.toCharArray();
        Arrays.sort(arr);
        s1=new String(arr);
        
        for(int i=0; i<=m-n; i++){
            String sub=s2.substring(i,i+n);

            char[] temp=sub.toCharArray();

            Arrays.sort(temp);

            String s3=new String(temp);

            if(s1.equals(s3)){
                return true;
            }
        }
        return false;
    }
}