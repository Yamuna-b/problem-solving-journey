/*
Input: n = 5

Output:
        1
      1   1
    1   2   1
  1   3   3   1
1   4   6   4   1

*/
             
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        int[][] arr = new int[n+1][n+1];
        for (int row = 1; row <= n; row++){
            for (int s = 1; s <= 2*(n-row); s++){
                System.out.print(" ");
            }
            for (int col = 1; col <= row; col++){
                if (col == 1 || col == row){
                    arr[row][col] = 1;
                }
                else{
                    arr[row][col] = arr[row-1][col-1] + arr[row-1][col];
                }
                System.out.print(arr[row][col]);
                if (col != row){
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    } 
}
