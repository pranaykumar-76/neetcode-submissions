class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer> bucket[] = new List[nums.length+1];
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int n : nums){
            hm.put(n,hm.getOrDefault(n,0)+1);
        }
        for(Map.Entry<Integer,Integer> key : hm.entrySet()){
            int freq = key.getValue();
            if(bucket[freq]==null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key.getKey());
        }
        int res[] = new int[k];
        int counter = 0;
        for(int i=bucket.length-1;i>=0&&counter<k;i--){
            if(bucket[i]!=null){
                for(Integer integer : bucket[i]){
                    res[counter++] = integer;
                }
            }
        }
        return res;
    }
}
