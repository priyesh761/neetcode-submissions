class Solution {
    public String foreignDictionary(String[] words) {
        int n = words.length;

        Map<Character, List<Character>> mp = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            for (char c : words[i].toCharArray()) {
                mp.putIfAbsent(c, new ArrayList());
                indegree.putIfAbsent(c, 0);
            }
            if (i == 0) {
                continue;
            }

            int l = Math.min(words[i].length(), words[i - 1].length());
            int j = 0;
            while (j < l && words[i].charAt(j) == words[i - 1].charAt(j)) {
                j++;
            }

            if (j == l) {
                if(words[i-1].length() > words[i].length()) return "";
                continue;
            }

            mp.get(words[i - 1].charAt(j)).add(words[i].charAt(j));
            indegree.compute(words[i].charAt(j), (k, v) -> v + 1);
            j++;
        }
        Queue<Character> qu = new ArrayDeque(); 
        for(var entry: indegree.entrySet()) {
            if(entry.getValue().equals(0)) {
                qu.add(entry.getKey());
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!qu.isEmpty()) {
            char c = qu.remove();
            sb.append(c);
            for(var dep: mp.get(c)) {
                int deg = indegree.compute(dep, (k,v)-> v-1);
                if(deg==0) {
                    qu.add(dep);
                }
            }
        }
        return indegree.size()==sb.length() ? sb.toString():"";
    }
}
