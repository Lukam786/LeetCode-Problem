
class Solution {
    public int equalPairs(int[][] grid) {

        HashMap<List<Integer>, Integer> map = new HashMap<>();

        // Step 1: Store rows in HashMap
        for(int i = 0; i < grid.length; i++) {

            List<Integer> temp = new ArrayList<>();

            for(int j = 0; j < grid.length; j++) {
                temp.add(grid[i][j]);
            }

            if(map.containsKey(temp)) {
                map.put(temp, map.get(temp) + 1);
            }
            else {
                map.put(temp, 1);
            }
        }

        int count = 0;

        // Step 2: Extract columns
        for(int c = 0; c < grid.length; c++) {

            List<Integer> temp = new ArrayList<>();

            for(int r = 0; r < grid.length; r++) {
                temp.add(grid[r][c]);
            }

            if(map.containsKey(temp)) {
                count += map.get(temp);
            }
        }

        return count;
    }
}
