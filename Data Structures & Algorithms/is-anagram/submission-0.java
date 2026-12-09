class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> freq = new HashMap<>();
        for(char c : s.toCharArray()) {
            freq.put(c,freq.getOrDefault(c,0)+1);
        }

        for(char c : t.toCharArray()) {
            if(!freq.containsKey(c)) return false;
            int nextCount = freq.get(c) - 1;
            if (nextCount == 0) {
                freq.remove(c);
            } else {
                freq.put(c, nextCount);
            }
        }
        return freq.isEmpty();
    }
}
