Using Java Steams API
Group the words by their first character and, for each group, concatenate the words in uppercase separated by a semicolon (;).
Input Example: ("apple", "banana", "apricot", "blueberry", "avocado")
Expected Output:
                a=APPLE;APRICOT;AVOCADO
                b=BANANA;BLUEBERRY
Given a String s = "aabbbcccc" , we have use java streams to convert this to another string op = "a2b3c4"

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CharacterCount {
public static void main(String[] args) {
String s = "aabbbcccc";

        String op = s.chars()
            .mapToObj(c -> (char)c)
            .collect(Collectors.groupingBy(
                c -> c,
                Collectors.counting()
            ))
            .entrySet()
            .stream()
            .map(e -> e.getKey() + e.getValue().toString())
            .collect(Collectors.joining());
        
        System.out.println(op); // Output: a2b3c4
    }
}

import java.util.regex.*;
import java.util.stream.*;

public class CharacterDecompression {
public static void main(String[] args) {
String compressed = "a2b3c4";

        // Pattern to match character followed by digits
        Pattern pattern = Pattern.compile("([a-zA-Z])(\\d+)");
        Matcher matcher = pattern.matcher(compressed);
        
        String original = Stream.iterate(matcher, m -> m.find() ? m : null)
            .takeWhile(Objects::nonNull)
            .map(m -> m.group(1).repeat(Integer.parseInt(m.group(2))))
            .collect(Collectors.joining());
        
        System.out.println(original); // Output: aabbbcccc
    }
}


 
