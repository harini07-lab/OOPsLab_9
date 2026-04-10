package Lab9;
class FibonacciThread extends Thread {
    boolean pause = false;
    public void run() {
        long f1 = 1, f2 = 1;
        System.out.println("Fibonacci Series:");
        System.out.print(f1 + " " + f2 + " ");
        for (int i = 3; i <= 50; i++) {
            long f3 = f1 + f2;
            System.out.print(f3 + " ");
            f1 = f2;
            f2 = f3;
        }
        try {
            System.out.println("\nFibonacci thread going to sleep...");
            Thread.sleep(3000); 
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Fibonacci thread resumed...");
    }
}
class PrimeThread extends Thread {
    public void run() {
        int count = 0, num = 2;
        System.out.println("\nPrime Numbers:");
        while (count < 25) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }
        System.out.println("\nPrime computation completed.");
    }
    boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
public class Q6 {
    public static void main(String[] args) {
        FibonacciThread fib = new FibonacciThread();
        PrimeThread prime = new PrimeThread();
        fib.setPriority(8);
        prime.setPriority(5);
        fib.start();
        prime.start();
    }
}
