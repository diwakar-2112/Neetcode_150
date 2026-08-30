class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer,Integer> m1 = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            m1.put(nums[i],m1.getOrDefault(nums[i],0)+1);
            if(m1.get(nums[i])>1){
                return true;
            }
        }
        return false;
    }
}