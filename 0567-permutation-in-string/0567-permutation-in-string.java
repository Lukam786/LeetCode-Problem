class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int freq1[]=new int[26];
        int freq2[]=new int[26];

        for(int i=0; i<s1.length(); i++){
            freq1[s1.charAt(i)-'a']++;
        }

        for(int j=0; j<s2.length(); j++){
            freq2[s2.charAt(j)-'a']++;

            if(j>=s1.length()){
                freq2[s2.charAt(j-s1.length())-'a']--;
            }
            if(Arrays.equals(freq1,freq2)){
                return true;
            }
        }
        return false;
    }
}