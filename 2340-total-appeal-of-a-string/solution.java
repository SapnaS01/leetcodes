class Solution {
    private static final int ALPHABET_SIZE = 26;

    public long appealSum(String s) {
        int[] lastSeen = new int[ALPHABET_SIZE];
        Arrays.fill(lastSeen, -1);

        long current = 0; 
        long total = 0;

        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';

            current += i - lastSeen[letter];
            total += current;
            lastSeen[letter] = i;
        }

        return total;
    }
}
