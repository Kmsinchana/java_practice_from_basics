import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class _16_completableFeature {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

//        this completable feature has a callback function which will help to complete the task in a single pipeline
//        CompletableFuture.supplyAsync(()->{
//            System.out.println("completable feature thread");
//            return "shivam";
//        }).thenAccept(name ->
//                System.out.println("sending a mail to "+name));
//
//
//    multiple feature can be combined togather
//        CompletableFuture<Integer> fetchingFromMutualFunds = CompletableFuture.supplyAsync(() -> {
//            System.out.println("fetching from mutual funds");
//            return 3000;
//        });
//
//        CompletableFuture<Integer> fetchingFromFD = CompletableFuture.supplyAsync(() -> {
//            System.out.println("fetching from FD");
//            return 4000;
//        });
//
//        fetchingFromFD
//                .thenCombine(fetchingFromFD,(a,b)->a+b)
//                .thenAccept((totalBalance)-> System.out.println("total balance is: "+totalBalance));

//        in executor service if the exception occurs then it will get caught only when we call .get() method before that it will be not caught but
//        in completable feature it will be get caught
        CompletableFuture<String> exceptionHandling = CompletableFuture.supplyAsync(() -> {
            System.out.println("executing a payment");
            if (true) {
                throw new RuntimeException("system failure");
            }
            return "payment completed successfully";
        }).exceptionally(ex -> {
            System.out.println(ex.getMessage());
            return "payment failed";
        });
        System.out.println(exceptionHandling.get());
    }
}
