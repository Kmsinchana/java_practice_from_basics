import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class _18_StreamString {
    public  static void main(String[] args){
//        Arrays.asList() → Partially mutable (you can update elements, but cannot add or remove).
//        new ArrayList<>(Arrays.asList()) → Fully mutable (you can add, remove and update).
        List<String> names = Arrays.asList("John", "David", "Alex", "John", "Robert", "David", "Ananya", "SaS","radar");

//        convert all string to uppercase
        List<String> upperString = names.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println(upperString);

//        string whose length is greater than 5
        List<String> stringGreaterThan5 = names.stream()
                .filter(s->s.length()>5)
                .collect(Collectors.toList());

        System.out.println(stringGreaterThan5);

//        Find First Non-Repeated Character in a String
//        Java's String class does not have a .stream() method. we need to use .chars and mapToObj

        String word = "happyh";
//          indexOf() returns the first occurrence of a character.
//          lastIndexOf() returns the last occurrence of a character.

        Character ch = word.chars() // returns IntStream
                .mapToObj(s->(char)s)//converting intstream to character
                .filter(s->word.indexOf(s)==word.lastIndexOf(s))
                .findFirst()
                .orElse(null);
        System.out.println(ch);

//        Check if any string in a list contains “API”.
        List<String> string2 = Arrays.asList("API","Java API","api","react","python","backed api");

//        if we only want to return boolean result then we can use anyMatch, allMatch, NoneMatch
//        anyMatch()	At least one element matches
//        allMatch()	Every element matches
//        noneMatch()	No elements match
        boolean b1 = string2.stream()
                .anyMatch(s->s.contains("API"));
        System.out.println(b1);

//        if i want to print the strings then i can't use anymatch because it only returns  true or false
        List<String> matches = string2.stream()
                .filter(s->s.contains("api"))
                .toList();
        System.out.println(matches);

//        group a string with length
        Map<Integer, List<String>> groupByLength = names.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(groupByLength);

//        Concatenate all strings in a list into a single string.
//        we can use .reduce() because it used to combine multiple elements of a stream into a single result.
        String ans = string2.stream()
                .reduce("",(s1,s2)->s1+" "+s2).trim();//.trim() removes unwanted white space
        System.out.println(ans);

//        find the longest string
        String longest = string2.stream()
                .reduce((str1,str2)->str1.length()>str2.length()?str1:str2)
                .orElse(null);
        System.out.println(longest);

//        another way to find the longest string
        String longest2 = string2.stream()
                .max(Comparator.comparing(ele->ele.length()))
                .orElse(null);
        System.out.println(longest2);

//        find the Palindromic string in a list

        List<String> pallinString = names.stream()
                .filter(w -> w.equals(new StringBuilder(w).reverse().toString()))
                .toList();
        System.out.println(pallinString);

    }
}
