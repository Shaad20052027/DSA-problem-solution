
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> ans = new ArrayList<>();

        int dir = 0;

        int top = 0;
        int down = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= down && left <= right) {

            // Direction 0: Left to Right
            if (dir == 0) {
                for (int i = left; i <= right; i++) {
                    ans.add(matrix[top][i]);
                }
                top++;
            }

            // Direction 1: Top to Bottom
            else if (dir == 1) {
                for (int i = top; i <= down; i++) {
                    ans.add(matrix[i][right]);
                }
                right--;
            }

            // Direction 2: Right to Left
            else if (dir == 2) {
                for (int i = right; i >= left; i--) {
                    ans.add(matrix[down][i]);
                }
                down--;
            }

            // Direction 3: Bottom to Top
            else if (dir == 3) {
                for (int i = down; i >= top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;
            }

            dir++;

            if (dir > 3) {
                dir = 0;
            }
        }

        return ans;
    }
}
