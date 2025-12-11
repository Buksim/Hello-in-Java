import java.util.*;

class Hello_User {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Hello User, Enter a Name: ");
        String Name = scanner.nextLine();
        System.out.println("Enter your Lucky Number: ");
        int lucky = scanner.nextInt();
        System.out.println("Hello " + Name + ", your Lucky Number is " + lucky + "show you are really hardworking.Keep it up!");
    }
}