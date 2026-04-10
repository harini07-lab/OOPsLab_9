package Lab9;
import java.util.Stack;
class ConvertThread extends Thread {
    String postfix;
    String result;
    ConvertThread(String postfix) {
        this.postfix = postfix;
    }
    public void run() {
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                stack.push(ch + "");
            }
            else {
                String op2 = stack.pop();
                String op1 = stack.pop();
                String expr = "(" + op1 + ch + op2 + ")";
                stack.push(expr);
            }
        }
        result = stack.pop();
        System.out.println("Converted Infix Expression: " + result);
    }
}
class DisplayThread extends Thread {
    ConvertThread ct;
    DisplayThread(ConvertThread ct) {
        this.ct = ct;
    }
    public void run() {
        try {
            ct.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Final Expression: " + ct.result);
    }
}
public class Q5 {
    public static void main(String[] args) {
        String postfix = "AB*CD/+";
        System.out.println("Postfix : "+postfix);
        ConvertThread t1 = new ConvertThread(postfix);
        DisplayThread t2 = new DisplayThread(t1);
        t1.start();
        t2.start();
    }
}