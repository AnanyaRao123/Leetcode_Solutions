class Solution {
    public int[] leftRightDifference(int[] nums) {
        int leftsum=0;
        int rightsum=0;
        int n=nums.length;
        int[] arr1 = new int[n];
        for(int i=0;i<n;i++){
            arr1[i] = rightsum;
            rightsum += nums[i];
        }
        int[] arr2 = new int[n];
        for(int i=n-1;i>=0;i--){
            arr2[i] = leftsum;
            leftsum += nums[i];
        }
        for(int i=0;i<n;i++){
            nums[i] = Math.abs(arr2[i]-arr1[i]);
        }
        return nums;
    }
}