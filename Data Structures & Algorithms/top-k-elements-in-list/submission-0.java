class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        ArrayList<Integer> result = new ArrayList<>(map.keySet());

        Collections.sort(result, (a, b) -> map.get(b) - map.get(a));

        int[] answer = new int[k];

        for (int i = 0; i < k; i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }
}