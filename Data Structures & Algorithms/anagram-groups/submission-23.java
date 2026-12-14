class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for(String str : strs){
            int count[] = new int[26];
            char letters[] = str.toCharArray();
            for(char letter : letters){
                count[letter - 'a']++;
            }
            String key = Arrays.toString(count);

            if(!groups.containsKey(key)){
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(str);
        }
        List<List<String>> anagrams = new ArrayList<>(groups.values());
        return anagrams;
    }
}
