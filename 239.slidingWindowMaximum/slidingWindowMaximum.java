class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        Deque<Integer> dq = new ArrayDeque<>(); // save index
        for (int right = 0; right < nums.length; right++) {
            // add to deque: first remove then add
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[right]) {
                dq.pollLast();
            }
            dq.offerLast(right);
            // if need remove expired left 
            if (right > k - 1 && dq.peekFirst() < right - k + 1) {
                dq.pollFirst();
            }
            // if the window is full
            if (right >= k - 1) res[right - k + 1] = nums[dq.peekFirst()];
        }
        return res;
    }
}