class Solution {
    public boolean isIsomorphic(String s, String t) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                boolean igualEnS = s.charAt(i) == s.charAt(j);
                boolean igualEnT = t.charAt(i) == t.charAt(j);

                if (igualEnS != igualEnT) {
                    return false;
                }
            }
        }

        return true;
    }
}
