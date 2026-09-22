package Lecture_6;

public class ArrayIndexOutOfBounds {
    public static void main(String[] args) {
        try {
            int[] nums = {1,2,3};
            System.out.println(nums[3]);
            System.out.println(10 / 0);
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        } catch(ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
