package Lecture_12;

import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        // 1. Optional.of() --> used only when value is guaranteed to be non-null
        Optional<String> str1 = Optional.of("Hello");
        System.out.println("str1 = " + str1);
        System.out.println("str1.get() = " + str1.get());

        // 2. Optional.empty() --> creates empty Optional
        Optional<String> empty = Optional.empty();
        System.out.println("empty.isPresent() = " + empty.isPresent());

        // 3. Optional.ofNullable() --> safe for null values
        Optional<String> str2 = Optional.ofNullable(null);
        System.out.println("str2.isPresent() = " + str2.isPresent());

        // 4. isPresent() --> checks whether value exists
        Optional<String> str3 = Optional.of("Raj");
        System.out.println("str3.isPresent() = " + str3.isPresent());

        // 5. get() --> gets the value if present, otherwise throws NoSuchElementException
        System.out.println("str3.get() = " + str3.get());

        // 6. orElse() --> returns default value if Optional is empty
        Optional<String> str4 = Optional.ofNullable(null);
        System.out.println("str4.orElse(\"Value is null\") = " + str4.orElse("Value is null"));

        // 7. orElseGet() --> returns value from supplier if Optional is empty
        Optional<String> str5 = Optional.ofNullable(null);
        System.out.println("str5.orElseGet(() -> \"Generated Value\") = " +
                str5.orElseGet(() -> "Generated Value"));

        // 8. ifPresent() --> executes code only when value is present
        Optional<String> str6 = Optional.of("Java");
        str6.ifPresent(value -> System.out.println("ifPresent -> " + value));

        // 9. map() --> transforms the value if present
        Optional<String> name = Optional.of("soumil");
        Optional<String> upperName = name.map(String::toUpperCase);
        System.out.println("upperName = " + upperName.orElse("No value"));

        // 10. filter() --> keeps value only if condition matches
        Optional<String> filtered = Optional.of("Java").filter(value -> value.startsWith("J"));
        System.out.println("filtered = " + filtered.orElse("No match"));

        // 11. flatMap() --> used when mapping returns another Optional
        Optional<String> flatOptional = Optional.of("HCL")
                .flatMap(value -> Optional.of(value.toLowerCase()));
        System.out.println("flatOptional = " + flatOptional.orElse("No value"));

        // 12. orElseThrow() --> throws exception if value is empty
        Optional<String> str7 = Optional.of("Student");
        System.out.println("str7.orElseThrow() = " + str7.orElseThrow());

        // Optional.of(null) is WRONG -> it throws NullPointerException
        try {
            Optional<String> wrong = Optional.of(null);
            System.out.println(wrong);
        } catch (NullPointerException e) {
            System.out.println("Optional.of(null) throws NullPointerException");
        }

        // 13. Optional.empty() can be used when you want an absent value safely
        Optional<String> country = Optional.empty();
        System.out.println("country.orElse(\"India\") = " + country.orElse("India"));
    }
}
