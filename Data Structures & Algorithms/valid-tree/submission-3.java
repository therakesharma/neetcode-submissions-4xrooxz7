class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < n; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] arr : edges) {
            adj.get(arr[0]).add(arr[1]);
            adj.get(arr[1]).add(arr[0]);
        }
        Set<Integer> visited = new HashSet<>();
        return dfs(0, -1, adj, visited) && visited.size() == n;
    }
    
    public boolean dfs(int curr, int parent, Map<Integer, List<Integer>>  adj, Set<Integer> visited ) {
        if (visited.contains(curr)) {
            return false;
        }
        visited.add(curr);
        for (int node : adj.get(curr)) {
            if (node == parent) {
                continue;
            }
            if (!dfs(node, curr, adj, visited)) {
                return false;
            }
        }
        return true; 
    }
}
