class Solution {
    public int islandPerimeter(int[][] grid) {
    	for (int i = 0; i < grid.length; i++) {
    		for (int j = 0; j < grid[0].length; j++) {
    			if (grid[i][j] == 1) {
    				return perimeter(grid, new boolean[grid.length * grid[0].length], 0, i, j);
    			}
    		}
    	}
        return 0;
        
    }
    
    public int perimeter(int[][] grid, boolean[] visited, int res, int i, int j) {
    	int index = (i * grid[0].length) + j;
    	
    	if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0) {
    		return res + 1;
    	}
        if (visited[index]) {
    		return res;
    	}
    	
    	int peri = res;
    	visited[index] = true;
    	
    	peri = perimeter(grid, visited, peri, i + 1, j);
    	peri = perimeter(grid, visited, peri, i - 1, j);
    	peri = perimeter(grid, visited, peri, i, j + 1);
    	return perimeter(grid, visited, peri, i, j - 1);
    	
    }
}