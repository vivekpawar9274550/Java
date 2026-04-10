// 3
package day10;

public class DemoThread {
    public static void main(String[] args) {
        Thread t1 = new Thread1();
        Thread t2 = new Thread(new Thread2());

        // thread of Thread1 class
        t1.start();

        // thread of Thread2 class
        t2.start();

        // thread from main class
        for(int i =0;i<10;i++){
            System.out.println(Thread.currentThread().getName() + " : " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
