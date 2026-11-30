/*
Input: n = 5

Output:
1 
1 2 
1 2 3 
1 2 3 4 
1 2 3 4 5 
1 2 3 4 
1 2 3 
1 2 
1

*/
class Main {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for (int row = 1; row < 2*n; row++){
            int totalColsInRow = row > n ? 2*n-row : row;
            for (int col = 1; col <= totalColsInRow; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
