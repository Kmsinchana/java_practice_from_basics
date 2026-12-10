public class _16_multiThreadingByRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println("thread creation");
    }

    public static void main(String[] args){
        Thread t1 = new Thread(new _16_multiThreadingByRunnable());
        t1.start();
    }
}
