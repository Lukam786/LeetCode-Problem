
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique group IDs to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Create item graph and group graph
        List<Set<Integer>> itemGraph = new ArrayList<>();
        List<Set<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new HashSet<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        int itemIndegree[] = new int[n];
        int groupIndegree[] = new int[m];

        // Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                if (itemGraph.get(prev).add(i)) {
                    itemIndegree[i]++;
                }

                // Group dependency
                if (group[i] != group[prev]) {

                    int prevGroup = group[prev];
                    int currGroup = group[i];

                    if (groupGraph.get(prevGroup).add(currGroup)) {
                        groupIndegree[currGroup]++;
                    }
                }
            }
        }

        // Topological sort of items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Topological sort of groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Store sorted items group-wise
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupItems.get(group[item]).add(item);
        }

        // Build final answer using group order
        int result[] = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            for (int item : groupItems.get(g)) {
                result[index] = item;
                index++;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    public List<Integer> topoSort(
        List<Set<Integer>> graph,
        int indegree[],
        int size) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int curr = q.remove();

            result.add(curr);

            for (int neighbor : graph.get(curr)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        return result;
    }
}
