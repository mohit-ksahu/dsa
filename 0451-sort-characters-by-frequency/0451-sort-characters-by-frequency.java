class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        List<Character>[] buckets = new ArrayList[s.length() + 1];

        for (char c : map.keySet()){
            int freq = map.get(c);

            if (buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }

            buckets[freq].add(c);
        }

        StringBuilder result = new StringBuilder();

        for (int i = s.length(); i > 0; i--){
            if (buckets[i] != null){
                for (char c : buckets[i]){
                    result.append(String.valueOf(c).repeat(i));
                }
            }
        }

        return result.toString();
    }
}
