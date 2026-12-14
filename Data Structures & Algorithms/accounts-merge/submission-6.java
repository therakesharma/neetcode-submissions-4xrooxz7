class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
    	int[] rank = new int[n];
    	int[] parent = new int[n];
    	for (int i = 0; i < n; i++) {
    		parent[i] = i;
    	}
    	
    	Map<String, Integer> emailToParent = new HashMap<>();
    	for (int i = 0; i < n; i++) {
    		for (int j = 1; j < accounts.get(i).size(); j++) {
    			String email = accounts.get(i).get(j);
    			if (emailToParent.get(email) != null) {
    				union(parent, rank, i, emailToParent.get(email));
    			} else {
    				emailToParent.put(email, i);
    			}
    		}
    	}
    	
    	Map<Integer, List<String>> mapping = new HashMap<>();
    	for (String email : emailToParent.keySet()) {
    		int p = find(parent, emailToParent.get(email));
    		List<String> emails = mapping.getOrDefault(p, new ArrayList<>());
    		emails.add(email);
    		mapping.put(p, emails);
    	}
    	
    	List<List<String>> result = new ArrayList<>();
    	for (Integer i : mapping.keySet()) {
    		List<String> emails = mapping.get(i);
    		Collections.sort(emails);
    		emails.add(0, accounts.get(i).get(0));
    		result.add(emails);
    	}
    	
    	return result;
    }
    
    public int find(int[] parent, int n) {
    	if (parent[n] != n) {
    		parent[n] = find(parent, parent[n]);
    	}
    	return parent[n];
    }
    
    public void union(int[] parent, int[] rank, int a, int b) {
    	int parent1 = find(parent, a);
    	int parent2 = find(parent, b);
    	
    	if (parent1 == parent2) {
    		return;
    	}
    	if (rank[parent1] > rank[parent2]) {
    		parent[parent2] = parent1;
    	} else if (rank[parent2] > rank[parent1]) {
    		parent[parent1] = parent2;
    	} else {
    		parent[parent2] = parent1;
    		rank[parent1] += rank[parent2];
    	}
    }
}