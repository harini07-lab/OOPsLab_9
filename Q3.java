package Lab9;
import java.util.Scanner;
class SinThread extends Thread {
    double x;
    double result;
    SinThread(double x) {
        this.x = x;
    }
    public void run() {
        result = 0;
        int n = 10; 
        for (int i = 0; i < n; i++) {
            double term = Math.pow(-1, i) * Math.pow(x, 2 * i + 1) / factorial(2 * i + 1);
            result += term;
        }
        System.out.println("Sin(x) using series = " + result);
        System.out.println("Sin(x) using Math class = " + Math.sin(x));
    }
    double factorial(int num) {
        double fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }
}
class CosThread extends Thread {
    double x;
    double result;
    CosThread(double x) {
        this.x = x;
    }
    public void run() {
        result = 0;
        int n = 10; 
        for (int i = 0; i < n; i++) {
            double term = Math.pow(-1, i) * Math.pow(x, 2 * i) / factorial(2 * i);
            result += term;
        }
        System.out.println("Cos(x) using series = " + result);
        System.out.println("Cos(x) using Math class = " + Math.cos(x));
    }
    double factorial(int num) {
        double fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }
}
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of x (in radians):");
        double x = sc.nextDouble();
        SinThread t1 = new SinThread(x);
        CosThread t2 = new CosThread(x);
        t1.start();
        t2.start();
        sc.close();
    }
}