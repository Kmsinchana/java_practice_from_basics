import java.util.*;
import java.util.stream.Collectors;

public class _18_EmployeeStreamMain {
    public static void main(String[] args){

        List<_18_EmployeeStream> employee = Arrays.asList(
             new _18_EmployeeStream(1, "Rahul", "IT", 50000),
             new _18_EmployeeStream(2, "Priya", "HR", 45000),
             new _18_EmployeeStream(3, "Amit", "IT", 70000),
             new _18_EmployeeStream(4, "Sneha", "Finance", 55000),
             new _18_EmployeeStream(5, "Kiran", "HR", 40000),
             new _18_EmployeeStream(6, "Arjun", "Finance", 70000),
             new _18_EmployeeStream(7, "Meera", "IT", 65000),
             new _18_EmployeeStream(8, "sanjay", "IT", 65000)
        );

//        find employee whose salary is greater than 50000
        List<_18_EmployeeStream> emp1 = employee.stream()
                .filter(emp->emp.getSalary()>50000)
                .toList();
        System.out.println(emp1);

//        top 2 highest paid employee
        List<_18_EmployeeStream> emp2 = employee.stream()
                .sorted(Comparator.comparingDouble(_18_EmployeeStream::getSalary).reversed())//we need to provide on which basis we need to sort the employee
                .limit(2)
                .toList();
        System.out.println(emp2);

//        sorting a employee by salary then by name
        List<_18_EmployeeStream> emp3 = employee.stream()
                .sorted(Comparator.comparing(_18_EmployeeStream::getSalary).thenComparing(_18_EmployeeStream::getName))
                        .toList();
        System.out.println(emp3);

        //    count employee in each department
        Map<String,Long> emp4 = employee.stream()
                .collect(Collectors.groupingBy(_18_EmployeeStream::getDepartment,Collectors.counting()));
        System.out.println(emp4);

//        total salary amount of each department
        Map<String,Double> emp5 = employee.stream()
                .collect(Collectors.groupingBy(_18_EmployeeStream::getDepartment,
                        Collectors.summingDouble(emp->emp.getSalary())));
        System.out.println(emp5);

//        average salary of each department
        Map<String,Double> emp6 = employee.stream()
                .collect(Collectors.groupingBy(_18_EmployeeStream::getDepartment,
                        Collectors.averagingDouble(_18_EmployeeStream::getSalary)));
        System.out.println(emp6);

//        find highest paid employee in each department
        Map<String, Optional<_18_EmployeeStream>> emp7 = employee.stream()
                .collect(Collectors.groupingBy(_18_EmployeeStream::getDepartment,
                        Collectors.maxBy(Comparator.comparing(_18_EmployeeStream::getSalary))));
        System.out.println(emp7);

//        convert a list of employee by comma separated string
        String employeeName = employee.stream()
                .map(emp->emp.getName())
                .collect(Collectors.joining(" "));
        System.out.println(employeeName);

//        print the employee name order doesn't matter the operation should happen faster

        employee.parallelStream()
                .map(emp->emp.getName())//converting employee list to name only
                .forEach(System.out::println);

//        sum of salary the operation should be fast
        Double sum = employee.parallelStream()
                .map(emp->emp.getSalary())
                .reduce(0.0, (a,b)->a+b);
        System.out.println(sum);

//        Find the second-highest salary in each department.
        Map<String, List<_18_EmployeeStream>> secondHighestSalaryOfDepartment = employee.stream()
                .collect(Collectors.groupingBy(_18_EmployeeStream::getDepartment
                        , Collectors.collectingAndThen(
                                Collectors.toList(),
                                employees -> {
                                    //find the second highest salary
                                    Optional<Double> secondHighest = employees.stream()
                                            .map(_18_EmployeeStream::getSalary)
                                            .distinct()
                                            .sorted(Comparator.reverseOrder())
                                            .skip(1)
                                            .findFirst();
                                    //return employee object
                                    return employees.stream()
                                            .filter(emp -> secondHighest.isPresent() && emp.getSalary() == secondHighest.get())
                                            .toList();
                                }
                        )));

        System.out.println(secondHighestSalaryOfDepartment);

//      Find the department with the highest number of employees.
//      Map.Entry is an interface in Java that represents one key-value pair inside a Map.
         Map.Entry<String,Long> result =employee.stream()
                .collect(Collectors.groupingBy(_18_EmployeeStream::getDepartment, Collectors.counting()))
                .entrySet()  //entrySet() gives us the key-value pairs from the Map.
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        System.out.println(result);

//        find employee whose salary are same
        Map<Double, List<_18_EmployeeStream>> salarysame = employee.stream()
                .collect(Collectors.groupingBy(_18_EmployeeStream::getSalary))
                .entrySet()
                .stream()
                .filter(e -> e.getValue().size() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        System.out.println(salarysame);

//        Find employees whose names start with 'A'
        List<_18_EmployeeStream> nameStartWithA = employee.stream()
                .filter(emp -> emp.getName().toUpperCase().startsWith("A"))
                .toList();
        System.out.println(nameStartWithA);
    }
}
