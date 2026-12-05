class Solution {
    public String resultingString(String s) {
        final int n = s.length();
        char[] stack = new char[n];
        int top = 0;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (top > 0 && areAdjacent(stack[top - 1], c)) {
                top--;
            } else {
                stack[top++] = c;
            }
        }
        return new String(stack, 0, top);
    }

    private boolean areAdjacent(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}
