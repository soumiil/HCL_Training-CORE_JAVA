package Lecture_6;

public class ExceptionHandling {
    public static void main(String[] args) {
        System.out.println(1);
        System.out.println(2);
        System.out.println(1 / 0);
        System.out.println(3);
    }
}

/**
 * Exceptions
 * 
 * Compile time:
 * checked exception
 * - class not found exception
 * - no such method exception
 * - I/O exceptions:
 *      EOF exception
 *      File not found
 *      Interuppted I/O exception
 * - SQL exception
 * - remote exception
 * - Interuppted exception
 * 
 * Run time:
 * unchecked exception
 * - arithmetic exception
 * - class cast exception
 * - null pointer exception
 * - index out of bound exception
 *      - array index out of bounds
 *      - string index out of bounds
 * - Illegal argument exception
 * 
 * Errors:
 * - virtual machine error
 * - linkage error
 * - assertion error
 * - stack overflow
 * - out of memory
 */

