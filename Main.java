//import java.util.Scanner;
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("enter the marks:- ");
//        int mark = scanner.nextInt();
////        System.out.println(mark);
//        if (mark >= 75) {
//            System.out.println("A");
//        }else if (mark >= 65){
//            System.out.println("B");
//        } else if (mark >=55) {
//            System.out.println("C");
//        }else {
//            System.out.println("F");
//        }
//    }
//}
import java.util.*;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static int user_input(){
        System.out.println("Inventory Management System");
        System.out.println("1. Add a item.");
        System.out.println("2. List all item.");
        System.out.println("3. Check stock.");
        System.out.println("4. Exit");
        System.out.println(' ');
        System.out.println("select from above options:- ");
        return scanner.nextInt();
    }
    public static void main(String[] args) {
        HashMap<String,Integer> stocks = new HashMap<String, Integer>();
        while (true){
            int user_input = user_input();
            if (user_input == 1) {
                System.out.print("enter the item name :- ");
                String item_name = scanner.next();
                System.out.print("enter the item quantity :- ");
                int item_quantity = scanner.nextInt();
                stocks.put(item_name, item_quantity);
            } else if (user_input == 2) {
                for (String i : stocks.keySet()){
                    System.out.println(i + '=' + stocks.get(i));
                }
            } else if (user_input == 3) {
                System.out.println("enter the item name :- ");
                String itemName = scanner.next();
                try {
                    int quantity = stocks.get(itemName);
                    System.out.println(itemName+ " = " + quantity);
                }catch (Exception e){
                    System.out.println("he item you entered is not in the system. try again later...");
                }
            } else if (user_input == 4) {
                break;
            }
        }
    }
}