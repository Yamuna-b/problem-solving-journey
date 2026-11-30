/*
Input: n = 5

Output:
    *
   * *
  * * *
 * * * *
* * * * *
 * * * *
  * * *
   * *
    *

*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for (int row = 1; row < 2*n; row++){
            int totalColsInRow = row > n ? 2*n-row : row;
            for (int spaces = 0; spaces < n - totalColsInRow; spaces++){
                System.out.print(" ");
            }
            for (int col = 1; col <= totalColsInRow; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
