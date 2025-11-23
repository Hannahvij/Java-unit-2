public class TwoDArrayExample {
    public static void main(String[] args) {
        int[][] num = {
            {10, 20},
            {30, 40}
        };

        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }
    }
}
