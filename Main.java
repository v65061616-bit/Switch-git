

// The .equals() method in Java is used to compare the logical equality (content) of two objects, returning true if they are considered equal based on the class's implementation.


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String fruit = in.next();

//        if (fruit.equals("mango"))  {
//            System.out.println("king of fruits");
//        }
//
//        if (fruit.equals("apple")) {
//            System.out.println("a sweet red fruit");
//        }
//        switch (fruit) {
//            case "Mango":
//                System.out.println("King of fruits");
//                break;
//            case "Apple":
//                System.out.println("A sweet red fruit");
//                break;
//            case "Orange":
//                System.out.println("Round fruit");       // if i will remove two breaks after orange and grapes and enter orange in the terminal then we will get , round fruit , small fruit , please enter a valid fruit as output.
//                break;
//            case "Grapes":
//                System.out.println("Small fruit");
//                break;
//            default:
//                System.out.println("please enter a valid fruit");
//        }
        switch (fruit) {                     // this is enhanced switch statement ( converted from old switch statements style using alt + enter ) , we don't need break in this!!
            case "Mango" -> System.out.println("King of fruits");
            case "Apple" -> System.out.println("A sweet red fruit");
            case "Orange" -> System.out.println("Round fruit");
            case "Grapes" -> System.out.println("Small fruit");
            default -> System.out.println("please enter a valid fruit");
        }

    }
}



