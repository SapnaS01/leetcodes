class Solution {
    private static final int ALPHABET_SIZE = 26;

    public int minDeletion(String s, int k) {
        int[] frequencies = new int[ALPHABET_SIZE];

        for (int i = 0; i < s.length(); i++) {
            frequencies[s.charAt(i) - 'a']++;
        }

        Arrays.sort(frequencies);

        int deletions = 0;

        for (int i = 0; i < ALPHABET_SIZE - k; i++) {
            deletions += frequencies[i];
        }

        return deletions;
    }
}
