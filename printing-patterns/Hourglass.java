/*
Input: n = 5

Output:
* * * * * 
 * * * * 
  * * * 
   * * 
    * 
    * 
   * * 
  * * * 
 * * * * 
* * * * * 

*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for(int row = 1; row <= 2*n; row++){
            int spaces = row<=n ? row-1 : 2*n-row; 
            for(int s = 1; s <= spaces; s++)
                System.out.print(" ");
            int col = row<=n ? n-row+1 : row-n;
            for (int c = 1; c <= col; c++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
