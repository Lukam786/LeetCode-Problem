class Solution {
    public List<String> getNeighbour(String word,HashSet<String>set){
        List<String> neighbours=new ArrayList<>();
        for(int i=0; i<word.length(); i++){
            for(char ch='a'; ch<='z'; ch++){
                if(ch==word.charAt(i)){
                    continue;
                }
                String newWord = word.substring(0,i) + ch + word.substring(i+1,word.length());
                if(set.contains(newWord)){
                    neighbours.add(newWord);
                }
            }
            
        }
        return neighbours;
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set=new HashSet<>(wordList);
        if(!set.contains(endWord)){
            return 0;
        }
        Queue<String> qu=new LinkedList<>();
        qu.add(beginWord);
      set.remove(beginWord);
        
        int level=0;
        while(!qu.isEmpty()){
        int currSize =qu.size();
        for(int i=0; i<currSize; i++){
            String node=qu.remove();
        if(node.equals(endWord)){
            return level+1;
           }
           List<String> neighbour=getNeighbour(node,set);
           for(String word:neighbour){
               qu.add(word);
               set.remove(word);
           }
        }
        level++;
          
        }
        return 0;
    }
}