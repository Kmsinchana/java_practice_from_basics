import java.util.function.Function;
import java.util.function.Predicate;

public class _17_BuildInFunctionalInterface {
    public static void main(String[] args){

        Function<Integer,Integer> f1 = x -> x*x*x;
        Function<Integer,Integer> f2 = x->x*2;

        System.out.println(f1.andThen(f2).apply(3));
        System.out.println(f2.andThen(f1).apply(3));
        System.out.println(f1.compose(f2).apply(3));

        Predicate<Integer> p1 = x->x>10;
        Predicate<Integer> p2 = x->x<50;
        System.out.println(p1.and(p2).test(30));
        System.out.println(p1.and(p2).test(60));
        System.out.println(p1.or(p2).test(60));
    }
}
