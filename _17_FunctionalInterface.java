@FunctionalInterface
public interface _17_FunctionalInterface {
    void method1();
    default void m1(){
        System.out.println("hello from default method");
    }
    static void m2(){
        System.out.println("hello from static method");
    }
}
