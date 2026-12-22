
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] a = new int[26];

        for (char c : s.toCharArray()) {
            a[c - 'a']++;
        }

        Arrays.sort(a);

        int dist = 0;
        int ans = 0;

        for (int i = 25; i >= 0; i--) {
            if (a[i] > 0) {
                dist++;

                if (dist > k) {
                    ans += a[i];
                }
            }
        }

        return ans;
    }
}
