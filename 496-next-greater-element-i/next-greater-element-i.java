class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int l = nums2.length;
        Deque<Integer> stk = new ArrayDeque<>(l);
        Map<Integer, Integer> hm = new HashMap<>(l, 1);


        for (int num : nums2) {
            while (!stk.isEmpty() && stk.getFirst() < num) {
                int small = stk.removeFirst();
                hm.put(small, num);
            }


            stk.addFirst(num);
        }


        for (int i = 0; i < nums1.length; i++)
            nums1[i] = hm.getOrDefault(nums1[i], -1);


        return nums1;
    }
}