/*
Input: n = 5

Output:
1 
2 3 
4 5 6 
7 8 9 10 
11 12 13 14 15 

*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        int val = 1;
        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= row; col++){
                System.out.print(val + " ");
                    val = val + 1;
            }
            System.out.println();
        }
    }
}
