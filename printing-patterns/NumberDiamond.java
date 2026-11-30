/*
Input: n = 4

Output:
    1
   212
  32123
 4321234
  32123
   212
    1
*/
class Main {
    public static void main(String[] args) {
        pattern(4);
    }
    static void pattern(int n){
        for (int row = 1; row <= 2 * n-1; row++){
            int elementsInRow = row > n ? 2 * n - row : row;
            for(int space = 0; space <= n - elementsInRow; space++){
                System.out.print(" ");
            }
            for(int col = elementsInRow; col >= 1; col--){
                System.out.print(col);
            }
            for(int col = 2; col <= elementsInRow; col++){
                System.out.print(col);
            }
            System.out.println();
        }
    }
}
