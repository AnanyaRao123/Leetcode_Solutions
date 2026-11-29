class Solution {
    public boolean containsDuplicate(int[] nums) {
        if(nums.length==0||nums.length==1){
            return false;
        }
        Set<Integer> arr = new HashSet<>();
        for(int i : nums){
            if(!arr.add(i)){
                return true;
            }
        }
        return false;
    }
}