class Solution {
    public int countComponents(int n, int[][] edges) {
    	Map<Integer, List<Integer>> graph = new HashMap<>();
    	for (int i = 0; i < n; i++) {
    	    graph.put(i, new ArrayList<>());
    	}
    	for (int[] arr: edges) {
    		graph.get(arr[0]).add(arr[1]);
    		graph.get(arr[1]).add(arr[0]);
    	}
    	
    	int counter = 0;
    	boolean[] visited = new boolean[n];
    	for (int i = 0; i < n; i++) {
    	    if (visited[i]) {
    	        continue;
    	    }
    		Queue<Integer> bfs = new ArrayDeque<>();
    		bfs.add(i);
    		while(!bfs.isEmpty()) {
    		    
    			int curr = bfs.poll();
    			if (visited[curr]) {
    	            continue;
    	        }
    			visited[curr] = true;
    			bfs.addAll(graph.get(curr));    			
    		}
    		counter++;
    	}
    	return counter;
    }
}
