package Lecture_16;

public class StringUtilityMethods {
    public static void main(String[] args) {
        String str = " Hello Java World ";
        String text = "Java Programming";
        String empty = "";
        String blank = " ";

        // Returns the number of UTF-16 code units in the string.
        System.out.println("1. length(): " + text.length());

        // Returns true only when the string has zero characters.
        System.out.println("2. isEmpty(): " + empty.isEmpty());

        // Returns true when the string is empty or contains only whitespace.
        System.out.println("3. isBlank(): " + blank.isBlank());

        // Returns the char value at the specified zero-based index.
        System.out.println("4. charAt(): " + text.charAt(2));

        // Returns the Unicode code point beginning at the specified index.
        System.out.println("5. codePointAt(): " + text.codePointAt(0));

        // Returns the part of the string from the given index to the end.
        System.out.println("6. substring(): " + text.substring(5));
        
        // Returns characters from the start index up to, but not including, the end index.
        System.out.println("substring(0, 4): " + text.substring(0, 4));

        // Compares this string with another string, including letter case.
        System.out.println("7. equals(): " + text.equals("Java programming"));

        // Compares strings without distinguishing uppercase and lowercase letters.
        System.out.println("8. equalsIgnoreCase(): " + text.equalsIgnoreCase("java programming"));

        // Compares strings lexicographically and returns a negative, zero, or positive value.
        System.out.println("9. compareTo(): " + "Apple".compareTo("Banana"));
        
        // Compares strings lexicographically without distinguishing letter case.
        System.out.println("10. compareToIgnoreCase(): " + "Apple".compareToIgnoreCase("Banana"));

        // Returns true if the string contains the specified character sequence.
        System.out.println("11. contains(): " + text.contains("Java"));

        // Returns a new string with the supplied string appended to this one.
        System.out.println("12. concat(): " + "Hello ".concat("Java"));

        // Returns the index of the first matching occurrence, or -1 if it is absent.
        System.out.println("13. indexOf(): " + text.indexOf("a"));
        
        // Returns the index of the last matching occurrence, or -1 if it is absent.
        System.out.println("14. lastIndexOf(): " + text.lastIndexOf("a"));

        // Checks whether the string begins with the specified prefix.
        System.out.println("15. startsWith(): " + text.startsWith("Java"));
        
        // Checks whether the string ends with the specified suffix.
        System.out.println("16. endsWith(): " + text.endsWith("Programming"));

        // Replaces every occurrence of the specified character with another character.
        System.out.println("17. replace(char, char): " + text.replace('a', 'o'));
        
        // Replaces every occurrence of a literal character sequence.
        System.out.println("18. replace(CharSequence, CharSequence): " + text.replace("Java", "Python"));
        
        // Replaces the first substring that matches the regular expression.
        System.out.println("19. replaceFirst(): " + text.replaceFirst("a", "o"));
        
        // Replaces every substring that matches the regular expression.
        System.out.println("20. replaceAll(): " + text.replaceAll("\\s", "-"));

        // Returns true if the entire string matches the regular expression.
        System.out.println("21. matches(): " + text.matches("Java.*"));
        
        // Splits on the given regular expression; join combines the resulting parts with a delimiter.
        System.out.println("22. split(): " + String.join(" | ", text.split(" ")));

        // Returns a new string with letters converted to lowercase.
        System.out.println("23. toLowerCase(): " + text.toLowerCase());
        
        // Returns a new string with letters converted to uppercase.
        System.out.println("24. toUpperCase(): " + text.toUpperCase());

        // Removes leading and trailing characters whose values are at most U+0020.
        System.out.println("25. trim(): [" + str.trim() + "]");
        
        // Removes leading and trailing Unicode whitespace.
        System.out.println("26. strip(): [" + str.strip() + "]");
        
        // Removes Unicode whitespace from the beginning of the string.
        System.out.println("27. stripLeading(): [" + str.stripLeading() + "]");
        
        // Removes Unicode whitespace from the end of the string.
        System.out.println("28. stripTrailing(): [" + str.stripTrailing() + "]");

        // Joins the supplied strings using the given delimiter.
        System.out.println("29. String.join(): " + String.join(", ", "Java", "Python", "Kotlin"));
        
        // Returns a string made by repeating this string the specified number of times.
        System.out.println("30. repeat(): " + "Java ".repeat(2));
        
        // Returns a stream containing the lines separated by line terminators.
        System.out.println("31. lines(): " + "First line\nSecond line".lines().count());
    }
}
