import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class _19_ComparableEmployeeMain {
    public static void main(String[] args){
        List<_19_ComparableEmployee> employees = new ArrayList<>();

        _19_ComparableEmployee e1 = new _19_ComparableEmployee(1,"emp1",19);
        _19_ComparableEmployee e2 = new _19_ComparableEmployee(5,"emp5",27);
        _19_ComparableEmployee e3 = new _19_ComparableEmployee(3,"emp3",29);
        _19_ComparableEmployee e4 = new _19_ComparableEmployee(2,"emp2",33);
        _19_ComparableEmployee e5 = new _19_ComparableEmployee(4,"emp4",34);

        System.out.println(e1.compareTo(e2));
        System.out.println(e2.compareTo(e1));

        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);

        Collections.sort(employees);
        for(_19_ComparableEmployee e:employees){
            System.out.println("id: "+e.getId() +" name: "+e.getName()+" Age: " +e.getAge());
        }



    }
}
