class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer>[] buckets = new List[nums.length + 1];

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : map.keySet()) {
            int streak = map.get(num);

            if (buckets[streak] == null) {
                buckets[streak] = new ArrayList<>();
            }
            buckets[streak].add(num);
        }

        int[] results = new int[k];
        int index = 0;

        for (int i = buckets.length - 1; i >= 0 && index < k; i--) {
            if (buckets[i] != null) {
                for (int num : buckets[i]) {
                    results[index++] = num;
                    if (index == k) {
                        break;
                    }
                }
            }
        }

        return results;
    }
}