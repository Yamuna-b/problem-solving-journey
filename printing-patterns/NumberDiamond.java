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
        for(int row = 1; row <= 2*n-1; row++){
            int r = row<=n ? row : 2*n-row;
            for(int spaces = 1; spaces <= n-r; spaces++){
                System.out.print(" ");
            }
            for(int c = 1; c <= 2*r-1; c++){
                System.out.print(c <= r ? r-c+1 : c-r+1);
            }        
            System.out.println(" ");
        }
    }
}
