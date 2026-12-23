class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        if(map.size()<=k){
            return 0;
        }

        List<Integer> counts = new ArrayList<>(map.values());
            Collections.sort(counts);


            int toRemove= counts.size()-k;
            int deletions = 0;
                for (int i = 0; i < toRemove; i++) {
                     deletions += counts.get(i);
        }
        return deletions;
    }
}