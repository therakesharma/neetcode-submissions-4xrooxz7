class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> emailToName = new HashMap<>();
        List<Set<String>> disjointSet = new ArrayList<>();
        
        for (List<String> account : accounts) {
            String name = account.get(0);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                if (find(disjointSet, email) == null) {
                    disjointSet.add(new HashSet<>(Set.of(email)));
                    emailToName.put(email, name);
                }
            }
        }
        
        for (List<String> account : accounts) {
            Set<String> first = null;
            for (int i = 1; i < account.size(); i++) {
                Set<String> second = find(disjointSet, account.get(i));
                if (first == null) {
                    first = second;
                } else if (first != second) {
                    union(disjointSet, first, second);
                }
            }
        }
        
        List<List<String>> results = new ArrayList<>();
        for (Set<String> account : disjointSet) {
            List<String> result = new ArrayList<>(account);
            String name = emailToName.get(result.get(0));
            Collections.sort(result);
            result.add(0, name);
            results.add(result);
        }
        
        return results;
        
    }
    
    private Set<String> find(List<Set<String>> disjointSet, String email) {
        for (Set<String> emails : disjointSet) {
            if (emails.contains(email)) {
                return emails;
            }
        }
        return null;
    }
    
    private void union(List<Set<String>> disjointSet, Set<String> set1, Set<String> set2) {
        set1.addAll(set2);
        disjointSet.remove(set2);
    }
}