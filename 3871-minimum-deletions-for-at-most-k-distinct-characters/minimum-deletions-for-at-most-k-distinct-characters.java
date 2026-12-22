class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinctCount = 0;

        // Count character frequencies and total distinct characters
        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) {
                distinctCount++;
            }
            freq[c - 'a']++;
        }

        // If distinct characters are already <= k, no deletions are needed
        if (distinctCount <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int deletions = 0;
        int toRemove = distinctCount - k;

        // Remove characters with the smallest non-zero frequencies first
        for (int f : freq) {
            if (f > 0) {
                deletions += f;
                toRemove--;
                if (toRemove == 0) {
                    break;
                }
            }
        }

        return deletions;
    }
}