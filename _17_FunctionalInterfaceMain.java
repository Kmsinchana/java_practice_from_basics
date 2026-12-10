public class _17_FunctionalInterfaceMain {

    public static void main(String[] args){
//        we need to create a child class just to implement and call a method
//        there will be a lot of redundent code
        _17_FunctionalInterface inter1 = new _17_FunctionalInterfaceChild();
        inter1.method1();

//        I can directly implement the interface without creating a child class
        _17_FunctionalInterface inter2 = new _17_FunctionalInterface() {
            @Override
            public void method1() {
                System.out.println("hello from main method implementation from main directly");
            }
        };
        inter2.method1();

//        we can further reduce the redundent code using lambda expression

        _17_FunctionalInterface inter3 = () -> System.out.println("hello from lambda expression");
        inter3.method1();


//        example2

        _17_FunctionalInterfaceMultiply multi = a-> a*a;
        System.out.println(multi.multiply(3));//the value returned here not to a multi

//        example 3
        _17_FunctionalInterfaceMultiTwo multitwo = (a,b) ->{
            int x = a*b;
            return x;
        };

        System.out.println(multitwo.multiply(4,6));
    }
}
