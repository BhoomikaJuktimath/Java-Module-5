import java.util.Scanner;

class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}

public class EmailCheck {
    
    static void validateEmail(String email) throws InvalidEmailException {
        if (!email.contains("@")) {
            throw new InvalidEmailException("Invalid Email! '@' symbol is missing.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        try {
            validateEmail(email);
            System.out.println("Email is valid.");
        } catch (InvalidEmailException e) {
            System.out.println(e.getMessage());
        }
    }
}
