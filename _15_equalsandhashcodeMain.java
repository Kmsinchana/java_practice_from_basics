import java.util.HashSet;

public class _15_equalsandhashcodeMain {
    public static void main(String[] args) {
        _15_equalsandhashcode obj1 = new _15_equalsandhashcode();
        obj1.id = 1;
        obj1.name = "sinchu";
        _15_equalsandhashcode obj2 = new _15_equalsandhashcode();
        obj2.id = 1;
        obj2.name = "sinchu";
//        if no equals method is override in th class then the equals methods will be taken from a object class so it will compare the reference hence result in the false
        System.out.println(obj1.equals(obj2));
//        if equals method is overriden then the above will result in true
//        if we override only equals and not hashcode then the hash related data set will not work properly
//        the hash set will not take the same entry twice it will add only once if we doesn't override the hascode method
//        then the hashset will not work properly it will return the size as 2
        HashSet<_15_equalsandhashcode> h1 = new HashSet<>();
        h1.add(obj1);
        h1.add(obj2);
        System.out.println(h1.size());
//        IMP
//        if we have hashset<Integer> or string or any wrapper class it will work properly because all wrapper class will be overriden the equals and hashcode method
//        _15_equalsandhashcode@ca3878b8 if we doesn't override the tostring we get the o/p as classname@hexdecinalhascode
//        if we override the toString() method then we get the meaningfull representation of the objects
        System.out.println(obj1);
    }
}
