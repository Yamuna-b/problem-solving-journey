/*
Input: n = 5

Output:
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
        for(int row = 1; row <= n; row++){
            for(int spaces = 1; spaces <= row-1; spaces++)
                System.out.print(" ");
            for (int col = 1; col <= n-row+1; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
