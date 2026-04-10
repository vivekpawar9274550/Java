// 6
package day10;

public class Counter {
    int count;

    public Counter() {
        count = 0;
    }

    // public synchronized void increment() {   // for 6,7,8
    public void increment() {   // for 9. we removed the synchronized keyword as we are using synchronized block in 9
        count++;
    }

    // public synchronized void showCount() {
    public void showCount() {
        System.out.println(count);
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
