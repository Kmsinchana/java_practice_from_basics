import java.util.*;
import java.util.stream.Collectors;

public class _18_Streams {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,4,3,6,7));
//        print even number
        list.stream()
                .filter(n->n%2==0)
                .forEach(System.out::println);
//        sun of integer
        int sum = list.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum);
//       sum of integer using reduce

        int sum1 = list.stream()
                .reduce(0,Integer::sum);
        System.out.println(sum1);

//        max of two number
        int max = list.stream()
                .reduce(0, Integer::max);
        System.out.println(max);

//        multiply all element
        int multi = list.stream()
                .reduce(1,(a,b)->a*b);
        System.out.println(multi);

//        find the average of even number
        double avg = list.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.println(avg);


//    remove duplicates and sort the list
        List<Integer> list2 = new ArrayList<>(Arrays.asList(1,1,2,5,6,5,4,2,10,12,20,15));

        List<Integer> sortedlist = list2.stream()
                .distinct()
//                .sorted() // by default ascending order sorting
//                for descending order
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(sortedlist);

//        print only the 2nd and 3rd element and return them as a list
        List<Integer> collect1 = list2.stream()
                .skip(1)
                .limit(2)   //this will limit on how much element it need to travers
                .collect(Collectors.toList());

        System.out.println(collect1);

//        find the count of elements in a list
//        Return Type: .count() always returns a long, not an int.

        Long count = list2.stream().count();
        System.out.println(count);

//        find a number starting with 1
//        Math.abs(n) will return an absolute value(remove the negative sign of a number)
//        Stream.toList() was introduced in Java 16 and returns an unmodifiable List.,Collectors.toList() has been available since Java 8 does not guarantee whether the returned List is mutable or immutable.
        List<Integer> number = list2.stream()
                .filter(n-> String.valueOf(Math.abs(n)).startsWith("1"))
                .toList();
//        the below operation is not possible we will get a compile error we can mute the list
//        number.add(20);
        System.out.println(number);

//        with maths operation
//        x=x/10 remove the last digit so we can use the code for start with 2 by changing return x ==2(we can change for any digit)
        List<Integer> resultWithoutString = list2.stream()
                .filter(n -> {
                    int x = Math.abs(n);
                    if (x == 0) return false;
                    while (x >= 10) {
                        x /= 10;
                    }
                    return x == 1;
                })
                .toList();
        System.out.println(resultWithoutString);

// find first element which is greater than 10
        Integer findfirst = list2.stream()
                .filter(n->n>10)
                .findFirst() //return type is Optional<T>, not a primitive value.
                .orElse(null);

        System.out.println(findfirst);
//        another way
        Optional<Integer> result = list2.stream()
                .filter(n -> n > 10)
                .findFirst();

        System.out.println(result.orElse(null));

//         Find Duplicate Elements in a List
        HashSet<Integer> unique = new HashSet<>();

        List<Integer> duplicateElement = list2.stream()
                .filter(s-> !unique.add(s))  //Set.add() returns false if the element is already present in the set
                .collect(Collectors.toList());
        System.out.println(duplicateElement);

//        frequency of each character(grouping each character with its frequency)
        Map<Integer, Long> frequency = list2.stream()
                .collect(Collectors.groupingBy(n->n, Collectors.counting()));
        System.out.println(frequency);

//        if we doen't want to count we just need to group then we can do as below
        Map<Boolean, List<Integer>> groupbyevenandodd = list2.stream()
                .collect(Collectors.groupingBy(n->n% 2 ==0));
        System.out.println(groupbyevenandodd);

//        Given a list of lists, flatten it into a single list
        List<List<Integer>> listoflist = Arrays.asList(
                Arrays.asList(1,4,7),
                Arrays.asList(3,7,9),
                Arrays.asList(10,20,11)
        );

        List<Integer> flatList = listoflist.stream().
                flatMap(l ->l.stream())  //convert inner list into stream and merge them
                .toList();
        System.out.println(flatList);

//        .partitioningBy() is a Java Stream collector that splits elements into two groups based on a boolean condition (Predicate), returning a Map<Boolean, List<T>>.
        Map<Boolean,List<Integer>> partition = list.stream()
                .collect(Collectors.partitioningBy(n->n>3));
        System.out.println(partition);

//        we can apply a second (downstream) collector—such as counting() or summingInt()—to transform or aggregate each group

        Map<Boolean,Long> partitionCount = list.stream()
                .collect(Collectors.partitioningBy(n->n>3,Collectors.counting()));
        System.out.println(partitionCount);

//        find the third largest
        Integer secondLargest = list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(2)
                .findFirst()
                .orElse(null);
        System.out.println(secondLargest);

//        find common element in two list
//        o(n2)
//        stream iteration uses o(n) +list.contains O(n)
        List<Integer> commonElement = list2.stream()
                .filter(e->list.contains(e))
                .toList();
        System.out.println(commonElement);
//        o(n) using set
//        hashset.contains use O(1) and stream iteration will take o(n)
        Set<Integer> set = new HashSet<>(list);
        List<Integer> commonElement2 = list2.stream()
                .filter(e->set.contains(e))
                //.filter(set::contains)
                .toList();
        System.out.println(commonElement2);
    }
}
