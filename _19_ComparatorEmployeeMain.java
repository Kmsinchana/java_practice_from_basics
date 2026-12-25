import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class _19_ComparatorEmployeeMain {
    public static void main(String[] args){
        List<_19_ComparatorEmployee> employees = new ArrayList<>();

        _19_ComparatorEmployee e1 = new _19_ComparatorEmployee(1,"emp1",19);
        _19_ComparatorEmployee e2 = new _19_ComparatorEmployee(5,"emp5",27);
        _19_ComparatorEmployee e3 = new _19_ComparatorEmployee(3,"emp3",22);
        _19_ComparatorEmployee e4 = new _19_ComparatorEmployee(2,"emp2",33);
        _19_ComparatorEmployee e5 = new _19_ComparatorEmployee(4,"emp4",20);

        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);
//sort by id
        Collections.sort(employees,(emp1,emp2)->{
            if(emp1.getId()>emp2.getId())
                return 1;
            else if (emp1.getId()<emp2.getId()) {
                return -1;
            }
            return 0;
        });
        System.out.println("*** sort by id");
        for(_19_ComparatorEmployee e:employees){
            System.out.println("id: "+e.getId() +" name: "+e.getName()+" Age: " +e.getAge());
        }

//        sort by age
        Collections.sort(employees,(emp1,emp2)->{
            if(emp1.getAge()>emp2.getAge())
                return 1;
            else if (emp1.getAge()<emp2.getAge()) {
                return -1;
            }
            return 0;
        });
        System.out.println("***sort by age***");
        for(_19_ComparatorEmployee e:employees){
            System.out.println("id: "+e.getId() +" name: "+e.getName()+" Age: " +e.getAge());
        }
//another way using the default method
        Collections.sort(employees,Comparator.comparing(emp->emp.getName()));
//        using method reference
//        Collections.sort(employees,Comparator.comparing(_19_ComparatorEmployee::getName));
//        to sort by id
//        Collections.sort(employees,Comparator.comparing(_19_ComparatorEmployee::getId));
        System.out.println("***sort by age***");
        for(_19_ComparatorEmployee e:employees){
            System.out.println("id: "+e.getId() +" name: "+e.getName()+" Age: " +e.getAge());
        }
    }
}
