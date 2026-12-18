
class Solution {
    public int longestSubstring(String s, int k) {
        int n = s.length();
        int max = 0;
        for(int i = 1; i <= 26; i++)
        {
            int l = 0, r = 0;
            int unique = 0;
            int count = 0;
            HashMap<Character,Integer> hm = new HashMap<>();
            while(r < n)
            {
                char ch = s.charAt(r);
                hm.put(ch, hm.getOrDefault(ch,0)+1);
                if(hm.get(ch) == 1)
                    unique++;
                if(hm.get(ch) == k)
                    count++;
                while(unique > i)
                {
                    char ch1 = s.charAt(l);
                    if(hm.get(ch1) == k)
                        count--;
                    hm.put(ch1, hm.get(ch1)-1);
                    if(hm.get(ch1) == 0)
                    {
                        hm.remove(ch1);
                        unique--;
                    }
                    l++;
                }
                if(unique == i && unique == count)
                    max = Math.max(max, r-l+1);
                r++;
            }
        }
        return max;
    }
}
