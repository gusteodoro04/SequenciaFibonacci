public class Fibonacci {
    

    public static void main(String[] args) {
        int n = 10; 
        System.out.println("Fibonacci of " + n + " is: " + fibonacciSimples(n));
        System.out.println("Fibonacci (Memoized) of " + n + " is: " + fibonacciMemoized(n));



     public static int fibonacciSimples(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacciSimples(n - 1) + fibonacciSimples(n - 2);
    }



    static int memo[] = new int[1000];

    public static int fibonacciMemoized(int n) {
        
        if (n <= 1) {
            return n;
        }
        if (memo[n] != 0) {
            return memo[n];
        }
        memo[n] = fibonacciMemoized(n - 1) + fibonacciMemoized(n - 2);
        return memo[n];
    }
    }

}