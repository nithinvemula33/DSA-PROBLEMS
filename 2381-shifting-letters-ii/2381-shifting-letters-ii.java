class Solution {
    public String shiftingLetters(String s, int[][] shifts) {

        int n = s.length();

        int[] diff = new int[n + 1];

        for (int[] shift : shifts) {

            int start = shift[0];
            int end = shift[1];

            int direction = shift[2] == 1 ? 1 : -1;

            diff[start] += direction;
            diff[end + 1] -= direction;
        }

        StringBuilder ans = new StringBuilder();

        int currentShift = 0;

        for (int i = 0; i < n; i++) {

            currentShift += diff[i];

            int shift = currentShift % 26;

            int ch = s.charAt(i) - 'a';

            int newChar = (ch + shift + 26) % 26;

            ans.append((char) ('a' + newChar));
        }

        return ans.toString();
    }
}