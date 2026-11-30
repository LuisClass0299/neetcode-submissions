class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //(key, list of strings with same frequency)
        Map<String, List<String>> groups = new HashMap<>();
        //for every str in strings
        for(String str : strs){
            //count frequency of letters, 26 is num letters alphabet
            int[] count = new int[26];
            //for every character in string
            for(char c : str.toCharArray()){
                //increment count for specific letter c
                count[c - 'a']++;
            }
            //turn frequency array into string consisting of frequency for ALL letters
            String key = Arrays.toString(count);

            //if specific frequency doesnt already exist
            if(!groups.containsKey(key)){
                //create a list for that frequency for First insertion
                groups.put(key, new ArrayList<>());
            }
            //add string to given freq array
            groups.get(key).add(str);
        }
        List<List<String>> anagrams = new ArrayList<>(groups.values());
        return anagrams;
    }
}
