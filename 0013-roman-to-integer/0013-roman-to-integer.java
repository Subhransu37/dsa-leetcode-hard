
class Solution {

    public int converter(String s, int i) {

        if (s.charAt(i) == 'I') return 1;
        else if (s.charAt(i) == 'V') return 5;
        else if (s.charAt(i) == 'X') return 10;
        else if (s.charAt(i) == 'L') return 50;
        else if (s.charAt(i) == 'C') return 100;
        else if (s.charAt(i) == 'D') return 500;
        else return 1000;
    }

    public int romanToInt(String s) {

        int ans = 0;
        int i = 0;

        while (i < s.length() - 1) {

            int current = converter(s, i);
            int next = converter(s, i + 1);

            if (current >= next) {
                ans += current;
                i++;
            }
            else {
                ans += next - current;
                i += 2;
            }
        }
        if (i < s.length()) {
            ans += converter(s, i);
        }

        return ans;
    }
}
