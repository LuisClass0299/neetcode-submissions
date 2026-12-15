class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        List<Integer>[] frequencys = new List[nums.length+1];
        for(int num : nums){
            count.merge(num, 1, Integer::sum);
        }
        for(int i = 0; i<=nums.length; i++){
            frequencys[i] = new ArrayList<>();
        }

        count.forEach((num, freq) -> {
            frequencys[freq].add(num);
        });
        int[] answer = new int[k];
        int index = 0;

        for(int i = frequencys.length - 1; i > 0; i--){
            for(int j : frequencys[i]){
                answer[index] = j;
                index++;
                if(index == k){
                    return answer;
                }
            }
        }
        return answer;
    }
}
