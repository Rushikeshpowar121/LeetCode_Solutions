class Solution {
    public int majorityElement(int[] nums) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;

        for(int i=0;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i],0) + 1);
        }

        for(Map.Entry<Integer, Integer> mp : map.entrySet()){
            if(mp.getValue() > (n/2)){
                return mp.getKey();
            }
        }
        return -1;
    }
}