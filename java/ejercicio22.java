class Solution {
    public int titleToNumber(String columnTitle) {
        int total = 0;

        for (int i = 0; i < columnTitle.length(); i++) {
            int valor = columnTitle.charAt(i) - 'A' + 1;
            total = total * 26 + valor;
        }

        return total;
    }
}
