class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //key value, every count of characters has an attached list
        Map<String, List<String>> groups = new HashMap<>();
        //loop through list of strs
        for(String str : strs){
            //character count
            int[] count = new int[26];
            //string broken down to character array
            char[] letters = str.toCharArray();
            //loop through char array
            for(char c : letters){
                //increment count at index of given char
                count[c - 'a']++;
            }
            //turn char count into a key
            String key = Arrays.toString(count);
            //create sublist if first time key found
            if(!groups.containsKey(key)){
                groups.put(key, new ArrayList<>());
            }
            //add str to list associated with its key/letters
            groups.get(key).add(str);
        }  
        List<List<String>> anagrams = new ArrayList<>(groups.values());
        return anagrams;
    }
}
