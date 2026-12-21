/*
Input: n = 5

Output:
    *
   * *
  *   *
 *     *
*       *
 *     *
  *   *
   * *
    *

*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for(int row = 1; row < 2*n; row++){
            int spaces = row<=n ? n-row : row-n;
            for(int s = 1; s <= spaces; s++){
                System.out.print(" ");
            }
            System.out.print("*");
            if (row != 1 && row != 2*n-1){
                int innerSpaces = row<=n ? 2*row-3 : 2*(2*n-row)-3;
                for (int s = 1; s <= innerSpaces; s++){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
