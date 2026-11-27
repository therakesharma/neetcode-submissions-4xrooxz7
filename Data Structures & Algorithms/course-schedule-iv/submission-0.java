class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        Map<Integer, List<Integer>> neighbours = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            neighbours.put(i, new ArrayList<>());
        }
        for (int[] arr : prerequisites) {
            int dCourse = arr[0];
            int mCourse = arr[1];
            neighbours.get(mCourse).add(dCourse);
        }
        List<Boolean> result = new ArrayList<>();
        for (int[] arr : queries) {
            int prereq = arr[0];
            int course = arr[1];
            boolean require = false;
            boolean[] visited = new boolean[numCourses + 1];
            Queue<Integer> bfs = new ArrayDeque<>();
            bfs.addAll(neighbours.get(course));

            while(!bfs.isEmpty()) {
                int curr = bfs.poll();
                if (visited[curr]) {
                    continue;
                }
                if (curr == prereq) {
                    require = true;
                    break;
                }
                visited[curr] = true;
                bfs.addAll(neighbours.get(curr));
            }

            result.add(require);
        }

        return result;
        
    }
}