
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
    static int atMost(int[] nums, int k) {
        int l = 0, r = 0;
        int ans = 0;
        int count = 0;
        while (r < nums.length) {
            if (nums[r] % 2 != 0) {
                count++;
        }
            while (count > k) {
                if (nums[l] % 2 != 0) {
                    count--;
                }
                l++;
            }
            ans += r - l + 1;
            r++;
        }
        return ans;
    }
}
