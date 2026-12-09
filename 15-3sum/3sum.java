class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        for(int i = 0 ; i < nums.length ; i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            int j = i+1 , k = nums.length - 1 ; 
            while(j<k){
                int m = nums[i]+nums[j]+nums[k];
                if(m<0) j++;
                else if(m>0) k--;
                else{
                    List<Integer> l = new ArrayList<>();
                    l.add(nums[i]);
                    l.add(nums[j]);
                    l.add(nums[k]);
                    list.add(l);
                    j++;
                    k--;
                    while(j<nums.length && nums[j] == nums[j-1]) j++;
                    while(k>=0 && nums[k] == nums[k+1]) k--;
                }
            }
        }
        return list;
    }
}