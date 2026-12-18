import java.util.*;
class Solution {
    public int numberOfSubstrings(String s, int k) {
        int n = s.length();
        int l = 0, r = 0;
        long total = (long)n * (n+1) / 2;
        long count = 0;
        HashMap<Character,Integer> hm = new HashMap<>();
        while(r < n)
        {
            char ch = s.charAt(r);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
            while(hm.getOrDefault(ch,0) >= k)
            {
                char ch1 = s.charAt(l);
                hm.put(ch1,hm.get(ch1)-1);
                if(hm.get(ch1) == 0)
                    hm.remove(ch1);
                l++;
            }
            count = count + (r-l+1);
            r++;
        }
        return (int)(total-count);
    }
}