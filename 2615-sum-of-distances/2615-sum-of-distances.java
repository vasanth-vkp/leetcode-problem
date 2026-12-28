class Solution {
    public long[] distance(int[] nums) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        long[] arr = new long[nums.length];

        for(int i = 0; i < nums.length; i++) {
            map.putIfAbsent(nums[i], new ArrayList<>());
            map.get(nums[i]).add(i);
        }

        for(int val : map.keySet()) {
            ArrayList<Integer> ls = map.get(val);

            long total = 0;

            for(int index : ls) {
                total += index;
            }

            long leftSum = 0;

            for(int k = 0; k < ls.size(); k++) {
                int index = ls.get(k);

                long leftCount = k;
                long rightCount = ls.size() - k - 1;
                long rightSum = total - leftSum - index;

                arr[index] = index * leftCount - leftSum
                           + rightSum - index * rightCount;

                leftSum += index;
            }
        }

        return arr;
    }
}