class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= edges.length; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] arr : edges) {
            adj.get(arr[0]).add(arr[1]);
            adj.get(arr[1]).add(arr[0]);
            if (!dfs(arr[0], -1, adj, new HashSet<>())) {
                return arr;
            }
        }
        return null;
    }
    
    public boolean dfs(int curr, int parent, List<List<Integer>> adj, Set<Integer> visited) {
        if (visited.contains(curr)) {
            return false;
        }
        visited.add(curr);
        for (int i : adj.get(curr)) {
            if (i == parent) {
                continue;
            }
            if (!dfs(i, curr, adj, visited)) {
                return false;
            }
        }
        return true;
    }
}
