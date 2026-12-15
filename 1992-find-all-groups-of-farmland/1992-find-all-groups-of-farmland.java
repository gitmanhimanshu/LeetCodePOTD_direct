import java.util.ArrayList;
import java.util.List;

class Solution {
    int bottom, right;

    public int[][] findFarmland(int[][] land) {
        List<List<Integer>> farmland = new ArrayList<>();

        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {
                if (land[i][j] == 1) {
                    bottom = i;
                    right = j;
                    List<Integer> currentFarmland = new ArrayList<>();
                    currentFarmland.add(i);
                    currentFarmland.add(j);
                    exploreFarmland(land, i, j);
                    currentFarmland.add(bottom);
                    currentFarmland.add(right);
                    farmland.add(new ArrayList<>(currentFarmland));
                }
            }
        }

        int[][] result = new int[farmland.size()][4];
        for (int i = 0; i < farmland.size(); i++) {
            for (int j = 0; j < farmland.get(i).size(); j++) {
                result[i][j] = farmland.get(i).get(j);
            }
        }

        return result;
    }

    void exploreFarmland(int[][] land, int i, int j) {
        if (i < 0 || j < 0 || j >= land[0].length || i >= land.length || land[i][j] == 0) {
            return;
        }

        bottom = Math.max(bottom, i);
        right = Math.max(right, j);
        land[i][j] = 0;

        exploreFarmland(land, i + 1, j);
        exploreFarmland(land, i, j + 1);
    }

}