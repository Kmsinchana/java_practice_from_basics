import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class _16_ExecutorService {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

// thread 1(way 1 I can write using a runnable class)
        Runnable runnable = () ->{
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("running a thread" +Thread.currentThread().getName());
        };

        executorService.execute(runnable);
        

//    threa 2 (way 2 directly writing runnable inside a execute method)
        executorService.execute(()->{
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("running a thread " +Thread.currentThread().getName());
        });

//        this main thread will not wait for the above execute method threads to finish task(we can use submit method)
        System.out.println("main thread " +Thread.currentThread().getName());

//        submit with runnable
        Future<?> run1 = executorService.submit(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("submit method with runnable " + Thread.currentThread().getName());
        });
        run1.get();
        System.out.println("this method always execute after the submit method");

//        submit with callable
        Future<Integer> balance1 = executorService.submit(() -> {
            System.out.println("fetching from mutual funds");
           return 3000;
        });
        Future<Integer> balance2 = executorService.submit(() -> {
            System.out.println("fetching from FD");
            return 4000;
        });

        Integer b1 = balance1.get();
        Integer b2 = balance2.get();
        System.out.println("total balance:");
        System.out.println(b1+b2);
        executorService.shutdown();
    }
}
