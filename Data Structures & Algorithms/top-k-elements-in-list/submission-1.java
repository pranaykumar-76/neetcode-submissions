class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int ans[] = new int[k];
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int n : nums){
            hm.put(n,hm.getOrDefault(n,0)+1);
        }
        ArrayList<Integer> keys = new ArrayList<>(hm.keySet());
        Collections.sort(keys,(a,b)->hm.get(b)-hm.get(a));
        for(int i=0;i<k;i++){
            ans[i]=keys.get(i);
        }
        return ans;
    }
}
