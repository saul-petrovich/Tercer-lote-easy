class Solution {
    public int hammingWeight(int n) {
        int cuenta = 0;

        while (n > 0) {
            if (n % 2 == 1) {
                cuenta++;
            }
            n = n / 2;
        }

        return cuenta;
    }
}
