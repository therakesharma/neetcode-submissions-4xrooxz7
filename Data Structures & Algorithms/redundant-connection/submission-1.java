class Solution {
    List<Set<Integer>> disjointSet = new ArrayList<>();
    public int[] findRedundantConnection(int[][] edges) {
        for (int[] arr : edges) {
            for (int ele : arr) {
                if (find(ele) == null) {
                    Set<Integer> set = new HashSet<>();
                    set.add(ele);
                    disjointSet.add(set);
                }
            }
        }
        for (int[] arr : edges) {
            Set<Integer> set1 = find(arr[0]);
            Set<Integer> set2 = find(arr[1]);
            if (set1 == set2) {
                return arr;
            }
            union(set1, set2);
        }
        
        return null;
    }
    
    private void union(Set<Integer> set1, Set<Integer> set2) {
        set1.addAll(set2);
        disjointSet.remove(set2);
    }
    
    private Set<Integer> find(int ele) {
        for (Set<Integer> set : disjointSet) {
            if (set.contains(ele)) {
                return set;
            }
        }
        return null;
    }
}
