
import java.util.*;
class Solution
{
    static int atMost(int[] nums, int k)
    {
        int l = 0, r = 0;
        int ans = 0;
        HashMap<Integer,Integer> hm = new HashMap<>();
        while(r < nums.length)
        {
            int ch = nums[r];
            hm.put(ch, hm.getOrDefault(ch,0)+1);
            while(hm.size() > k)
            {
                int ch1 = nums[l];
                hm.put(ch1, hm.get(ch1)-1);
                if(hm.get(ch1) == 0)
                    hm.remove(ch1);
                l++;
            }
            ans = ans + (r-l+1);
            r++;
        }
        return ans;
    }
    public int subarraysWithKDistinct(int[] nums, int k)
    {
        return atMost(nums,k) - atMost(nums,k-1);
    }
}
