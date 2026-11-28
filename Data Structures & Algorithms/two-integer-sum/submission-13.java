class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = {};
        //val, index
        Map<Integer, Integer> pair = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            //val needed to complete pair
            int comp = target - nums[i];
            //check if val exists in map
            if(pair.containsKey(comp)){
                //return index of val + curr index for full pair index
                ans = new int[] {pair.get(comp), i};
                break;
            }
            pair.put(nums[i], i);
        }
        return ans;
    }
}
