package Lecture_6.Assignments;

public class InsufficientBalance {
    public static void withdraw(int amount, int balance) throws InsufficientBalanceException {
        if(amount > balance) {
            throw new InsufficientBalanceException();
        }
    }
    public static void main(String[] args) throws InsufficientBalanceException {
        int balanc= 100;
        withdraw(101, balanc);
        
    }

}

class InsufficientBalanceException extends Exception {
    
    @Override
    public String getMessage() {
        return "Insufficient balance";
    }
}
