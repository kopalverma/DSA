class Solution {
    public void swap(int[] nums , int i , int j){
        int temp = nums[j];
        nums[j] = nums[i];
        nums[i] = temp;
    }
    public void reverse(int[] nums , int i , int j){
        while(i<j){
            swap(nums , i , j);
            i++;
            j--;
        }
    }
    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while(i>=0 && nums[i+1]<=nums[i]){
            i--;
        }
        if(i>=0){
            int j = nums.length - 1;
            while(j>=0 && nums[j]<=nums[i]){
                j--;
            }
            swap(nums, i , j);
        }
        reverse(nums , i+1 , nums.length - 1);
    }
}