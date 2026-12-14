class Solution {
    public int[] findRedundantConnection(int[][] edges) {
    	int[] rank = new int[edges.length + 1];
    	int[] parent = new int[edges.length + 1];
    	for (int i = 0; i < parent.length; i++) {
    		parent[i] = i;
    	}
    	
    	for (int[] arr : edges) {
    		int parentA = find(parent, arr[0]);
    		int parentB = find(parent, arr[1]);
    		
    		if (parentA == parentB) {
    			return arr;
    		}
    		
    		union(parent, rank, arr[0], arr[1]);
    	}
    	
    	return null;
    	
    }
    
    private int find(int[] parent, int n) {
    	if (n != parent[n]) {
    		parent[n] = find(parent, parent[n]);
    	}
    	return parent[n];
    }
    
    private void union(int[] parent, int[] rank, int a, int b) {
    	int aParent = find(parent, a);
    	int bParent = find(parent, b);
    	
    	if (aParent == bParent) {
    		return;
    	}
    	
    	if (rank[aParent] > rank[bParent]) {
    		parent[bParent] = aParent;
    	} else if (rank[bParent] > rank[aParent]) {
    		parent[aParent] = bParent;
    	} else {
    		rank[aParent]++;
    		parent[bParent] = aParent;
    	}
    }
}
