class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        List<Integer>[] freq = new List[nums.length+1];
        
        for(int i = 1; i < freq.length; i++){
            freq[i] = new ArrayList<>();
        }

        for(int num : nums){
            count.merge(num, 1, Integer::sum);
        }

        count.forEach((num, frequency) -> {
            freq[frequency].add(num);
        });

        int[] res = new int[k];
        int index = 0;
        for(int i = freq.length - 1; i > 0; i--){
            for(int j : freq[i]){
                res[index] = j;
                index++;
                if(index == k){
                    return res;
                }
            }
        }
        return res;
    }
}
