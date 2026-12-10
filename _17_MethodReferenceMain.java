import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class _17_MethodReferenceMain {
    public static void main(String[] args){
//        with functional interface
        _17_FunctionalInterfaceMethodReference c1 = (a,b)->{
           return _17_MethodReferanceClass.add(a,b);
        };
        System.out.println(c1.calculate(10,20));

//        with method reference(type 1 static method reference)
//        ClassName::staticMethodName
        _17_FunctionalInterfaceMethodReference c2 = _17_MethodReferanceClass::add;
        System.out.println(c2.calculate(10,20));


//        ******Type 2**********

//        type two method reference Instance Method Reference of a Particular Object
        _17_MethodReferanceClass obj1 = new _17_MethodReferanceClass();

        _17_FunctionalInterfaceMethodReference c3 = (a,b)->{
            return obj1.multiply(a,b);
        };
        System.out.println(c1.calculate(10,20));

//        using method reference
//        objectName::instanceMethodName
        _17_FunctionalInterfaceMethodReference c4 = obj1::multiply;
        System.out.println(c1.calculate(10,20));

//        ****Type 3****
//        Instance Method Reference of an Arbitrary Object
//        difference from type two is that it will take the object as input and calling a function from that object

        _17_FunctionalInterfaceMethodReference2 s = (str)->{
            return str.length();
        };
        System.out.println(s.calculate("Sichana"));

//        using method reference
//        ClassName::instanceMethodName
        _17_FunctionalInterfaceMethodReference2 s2 = String::length;
        System.out.println(s.calculate("Sichana"));

//        ****Type 4: Constructor Reference*********

        Supplier<List<Integer>> l1 = () -> new ArrayList<>();
        System.out.println(l1.get());

//        method reference
        Supplier<List<Integer>> l2 = ArrayList::new;
    }
}
