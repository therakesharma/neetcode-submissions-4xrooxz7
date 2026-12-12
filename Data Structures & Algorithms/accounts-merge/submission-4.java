


class Solution {

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> emailToName = new HashMap<>();
        List<Set<String>> disjointSet = new ArrayList<>();
        for (List<String> account : accounts) {
            String name = account.get(0);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                emailToName.put(email, name);
                if (find(disjointSet, email) == null) {
                    Set<String> set = new HashSet<>();
                    set.add(email);
                    disjointSet.add(set);
                }
            }
        }

        // Merge emails belonging to the same account.
        for (List<String> account : accounts) {
            Set<String> firstSet = null;
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                Set<String> currentSet = find(disjointSet, email);
                if (firstSet == null) {
                    firstSet = currentSet;
                } else if (firstSet != currentSet) {
                    union(disjointSet, firstSet, currentSet);
                }
            }
        }

        // Construct the result.
        List<List<String>> result = new ArrayList<>();
        for (Set<String> emails : disjointSet) {
            List<String> mergedEmails = new ArrayList<>(emails);
            Collections.sort(mergedEmails);
            mergedEmails.add(0, emailToName.get(mergedEmails.get(0)));
            result.add(mergedEmails);
        }

        return result;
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
