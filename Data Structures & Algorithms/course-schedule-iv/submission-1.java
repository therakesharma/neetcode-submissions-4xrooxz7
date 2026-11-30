class Solution {
	Map<Integer, Set<Integer>> prerequisiteMap;
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
    	prerequisiteMap = new HashMap<>();
    	Map<Integer, List<Integer>> edgesMap = new HashMap<>();
    	
    	for (int i = 0; i < numCourses; i++) {
    		List<Integer> edges = new ArrayList<>();
    		Set<Integer> prerequisite = new HashSet<>();
    		
    		edgesMap.put(i, edges);
    		prerequisiteMap.put(i, prerequisite);
    		
    	}
    	
    	for (int[] arr : prerequisites) {
    		int course = arr[1];
    		int prerequisite = arr[0];
    		edgesMap.get(course).add(prerequisite);
    	}
    	
    	boolean[] visited = new boolean[numCourses];
    	for (int i = 0; i < numCourses; i++) {
    		dfs(edgesMap, visited, i);
    	}
    	
    	System.out.println("edgesMap -> " + edgesMap.toString());
    	System.out.println("prerequisiteMap -> " + prerequisiteMap.toString());
    	
    	List<Boolean> result = new ArrayList<>();
    	for (int[] arr : queries) {
    		if (prerequisiteMap.get(arr[1]).contains(arr[0])) {
    			result.add(true);
    		} else {
    			result.add(false);
    		}
    	}
    	
    	return result;
    }
    
    public void dfs(Map<Integer, List<Integer>> edgesMap, boolean[] visited, int curr) {
    	if (edgesMap.get(curr).isEmpty()) {
    		return;
    	}
    	if (visited[curr] == true) {
    		return;
    	}
    	visited[curr] = true;
    	for (int edge : edgesMap.get(curr)) {
    		dfs(edgesMap, visited, edge);
    		prerequisiteMap.get(curr).add(edge);
    		prerequisiteMap.get(curr).addAll(prerequisiteMap.get(edge));
    	}
    	
    }
    
    
}