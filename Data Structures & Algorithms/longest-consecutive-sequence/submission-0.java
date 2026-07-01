class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            hs.add(nums[i]);
        }
        int res = 0;
        for(int num : nums){
            int streak = 0, curr = num;
            while(hs.contains(curr)){
                streak++;
                curr++;
            }
            res = Math.max(res,streak);
        }
        return res;
    }
}
