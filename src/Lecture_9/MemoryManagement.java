package Lecture_9;

import java.util.*;

public class MemoryManagement {
    public static void main(String[] args) {
        List<int[]> list = new ArrayList<>();
        int count = 0;
        while(true) {
            list.add(new int[250000]);
            count++;
            System.out.println("Allocated block: " + count);
        }
    }
}

/**
 * Memory consists of:
 * - Variables in stack
 * - Objects in heap
 * - Classes (metadata in JVM)
 * 
 * JVM :
 * - java virtual machine
 * - allocate memory, use/update memory
 * -- example: 
 *      int x = 4; (user defined data type)
 *      JVM have to declare x variable whose value is 4
 * - new keyword allocate memory in heap for an object
 * 
 * 
 * 
 * 
 * GARBAGE COLLECTION
 * In java there is a concept called Grabage Collection for this memory
 * management and it will be done in heap memory as object is allocated.
 * Jvm is responsible for all this
 */
