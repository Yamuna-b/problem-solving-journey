/*
Input: n = 5

Output:
*        *
**      **
***    ***
****  ****
**********
****  ****
***    ***
**      **
*        *

*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for(int row = 1; row <= 2*n-1; row++){
            int r = row<=n ? row : 2*n-row;
            for(int c = 1; c <= r; c++){
                System.out.print("*");
            }
            for(int spaces = 1; spaces <= 2*n-2*r; spaces++){
                System.out.print(" ");
            }
            for(int c = 1; c <= r; c++){
                System.out.print("*");
            }       
            System.out.println();
        }
    }
}
