class Solution {
    public int[] twoSum(int[] nums, int target) {
    //     Map<Integer, Integer> map = new HashMap<>();

    //     for(int i=0;i<nums.length;i++){
    //         map.put(nums[i],i);
    //         //[3:0,4:1,5:2,6:3]
    //         //Key:Value
    //     }
    //     for(int i=0;i<nums.length;i++){
    //         int findthenum = target-nums[i];
    //         if(map.containsKey(findthenum) && map.get(findthenum)!=i){
    //             return new int[]{
    //                 Math.min(map.get(findthenum),i),
    //                 Math.max(map.get(findthenum),i)
    //                 };
    //         }
    //     }

    // return new int[]{-1,-1};
     
     Map<Integer,Integer> map = new HashMap<>();
     for(int i=0;i<nums.length;i++){
        int findthenums=target-nums[i];
        if(map.containsKey(findthenums)){
            return new int[]{
                map.get(findthenums),i
            };
        }
        map.put(nums[i],i);
     }
     return new int[]{-1,-1};
    }
}

