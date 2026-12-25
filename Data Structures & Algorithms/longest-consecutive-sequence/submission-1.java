class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0 || nums==null){
            return 0;
        } 
        Set<Integer> set = new HashSet<>();
        int longest=0;
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        
        for(int num:nums){
            if(!set.contains(num-1)){
            int count=1;
            int current=num;
             
             while(set.contains(current+1)){
                count++;
                current++;
             }
              longest=Math.max(longest,count);
        }
        }
        return longest;
    }
}
