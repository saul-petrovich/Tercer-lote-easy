import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> resultado = new ArrayList<>();
        int i = 0;

        while (i < nums.length) {
            int inicio = nums[i];
            int j = i;

            while (j + 1 < nums.length && nums[j + 1] == nums[j] + 1) {
                j++;
            }

            if (j == i) {
                resultado.add(String.valueOf(inicio));
            } else {
                resultado.add(inicio + "->" + nums[j]);
            }

            i = j + 1;
        }

        return resultado;
    }
}
