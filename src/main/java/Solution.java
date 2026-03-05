class Solution {
    public int minOperations(String s) {
        int first = 1;
        int second = 0;
        int c1 = 0;
        int c2 = 0;
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - '0';
            if (ch != first) {
                c1++;
            } else c2++;
            first = 1 - first;
            second = 1 - second;
        }

        return Math.min(c1, c2);
    }
}