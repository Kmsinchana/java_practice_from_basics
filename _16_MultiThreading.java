public class _16_MultiThreading extends Thread{
    @Override
    public void run() {
        System.out.println("Task running");
    }
    public static void main(String[] args){
       _16_MultiThreading t1 = new _16_MultiThreading();
       _16_MultiThreading t2 = new _16_MultiThreading();
       t1.start();
       t2.start();
    }
}
