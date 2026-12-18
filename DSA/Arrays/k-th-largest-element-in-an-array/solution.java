class Solution {
    public int kthLargestElement(int[] nums, int k) {
        int n=nums.length;
        if(n<0) return 1;
        Arrays.sort(nums);
        
        return nums[n-k];
    }
}
