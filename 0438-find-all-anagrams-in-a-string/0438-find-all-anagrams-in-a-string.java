class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n = s.length();
        int m = p.length();
        if(m > n)
            return res;
        char p1[] = p.toCharArray();
        Arrays.sort(p1);
        String p11 = String.valueOf(p1);
        for(int i = 0; i <= n-m; i++)
        {
            String s1 = s.substring(i, i+m);
            char s11[] = s1.toCharArray();
            Arrays.sort(s11);
            String s12 = String.valueOf(s11);
            if(p11.equals(s12))
                res.add(i);
        }
        return res;
    }
}