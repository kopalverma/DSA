class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer , Integer> map = new HashMap<>();
        int pSum = 0 ;
        int cnt = 0 ;
        map.put(pSum , 1);
        for(int i = 0 ; i<nums.length ; i++){
            pSum = nums[i]+pSum;
            int remove = pSum - k;
            if(map.containsKey(remove)) cnt += map.get(remove);
            if(!map.containsKey(pSum)) map.put(pSum , 1);
            else{
                map.put(pSum , map.get(pSum)+1);
            } 
        }
        return cnt;
    }
}