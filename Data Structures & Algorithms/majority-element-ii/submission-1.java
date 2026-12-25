class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length/3;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int key:nums){
            map.put(key, map.getOrDefault(key,0)+1);
        }
        ArrayList<Integer> result=new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue()>n){
                result.add(entry.getKey());
            }
        }
        return result;
    }
}