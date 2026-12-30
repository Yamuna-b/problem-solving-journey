/*
Input: n = 4

Output:
****
*  *
*  *
****

*/
class Main {
    public static void main(String[] args) {
        pattern(4);
    }
    static void pattern(int n){
        if (n == 1){
            System.out.print("*");
            return;
        }
        for(int row = 1; row <= n; row++){
            System.out.print("*");
            for(int col = 1; col <= n-2; col++){
                if(row == 1 || row == n){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.print("*");
            System.out.println();
        }
    }
}
