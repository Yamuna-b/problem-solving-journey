/*
Input: n = 5

Output:
    *
   * *
  *   *
 *     *
*********

*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for(int row = 1; row <= n; row++){
            for(int spaces = 1; spaces <= n-row; spaces++){
                System.out.print(" ");
            }
            if (row == 1){
                System.out.print("*");
            }
            else if (row == n){
                for (int col = 1; col <= 2*n-1; col++){
                    System.out.print("*");
                }
            }
            else{
                System.out.print("*");
                for(int spaces = 1; spaces <= 2*row-3; spaces++){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
