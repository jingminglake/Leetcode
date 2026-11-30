class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len1 = s1.length();
        int len2 = s2.length();
        int[] h1 = new int[26];
        int[] h2 = new int[26];
        int needC = 0; // expected distinct character
        for (int i = 0; i < len1; i++) {
            char c = s1.charAt(i);
            h1[c - 'a']++;
            if (h1[c - 'a'] == 1) needC++;
        }

        int realC = 0;
        for (int right = 0; right < len2; right++) {
            // add rightC
            char cRight = s2.charAt(right);
            h2[cRight - 'a']++;
            if (h2[cRight - 'a'] == h1[cRight - 'a']) realC++;

            // if need drop left
            if (right >= len1) {
                char cLeft = s2.charAt(right - len1);
                if (h2[cLeft - 'a'] == h1[cLeft - 'a']) realC--;
                h2[cLeft - 'a']--;
            }

            if (realC == needC) return true;
        }
        return false;
    }
}

/*
s1 = "ab", s2 = "ba"      期望 true
h1 = {a: 1, b: 1} , needC = 2

h2 = {a: 1, b: 1}, realC = 2

i = 0 needC == realC return true


例 2：s1 = "ab", s2 = "aab"     期望 true
h1 = {a:1, b:1}, needC = 2

h2 = {a: 2}, realC = 1

i = 0 needC:2 == realC:1 false cStart = 'a', cEnd = 'b'
                             h2['a']:2 == h1['a']:1 false
                             h2['b']:1 == h1['b']:1 realC = 1+1 = 2
i = 1 needC == realC return true

*/