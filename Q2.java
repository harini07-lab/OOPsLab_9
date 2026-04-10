package Lab9;
class MyRunnable implements Runnable {
    Thread t;
    MyRunnable() {
        t = new Thread(this); 
        t.start();           
    }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Child Thread: " + i);
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
public class Q2 {
    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable();
        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread: " + i);
        }
    }
}
