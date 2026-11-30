
class Solution {
    public int numSub(String s) {

        long count = 0;
        long result = 0;

        int mod = 1000000007;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '1') {
                count++;
                result = (result + count) % mod;
            } 
            else {
                count = 0;
            }
        }

        return (int) result;
    }
}
