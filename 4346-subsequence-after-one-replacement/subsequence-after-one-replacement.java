
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) return false;

        int[] left = new int[m + 1];
        int[] right = new int[m + 1];

        int j = 0;

        // Prefix matching
        for (int i = 0; i < m; i++) {
            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == n) {
                left[i + 1] = n + 1;
            } else {
                j++;
                left[i + 1] = j;
            }

            if (left[i + 1] == n + 1) {
                for (int k = i + 2; k <= m; k++)
                    left[k] = n + 1;
                break;
            }
        }

        // Suffix matching
        j = n - 1;
        right[m] = n;

        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        // Try replacing one character
        for (int i = 0; i < m; i++) {
            if (left[i] < right[i + 1])
                return true;
        }

        return false;
    }
}
