/*
Input: n = 5

Output:
**********
****  ****
***    ***
**      **
*        *
*        *
**      **
***    ***
****  ****
**********


*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for(int row = 1; row <= 2*n; row++){
            int r = row<=n ? row : 2*n-row+1;
            for(int c = 1; c <= n-r+1; c++){
                System.out.print("*");
            }
            for(int spaces = 1; spaces <= 2*r-2; spaces++){
                System.out.print(" ");
            }
            for(int c = 1; c <= n-r+1; c++){
                System.out.print("*");
            }       
            System.out.println();
        }
    }
}
