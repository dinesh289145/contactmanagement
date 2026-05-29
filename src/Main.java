import controller.ContactController;
import view.ContactView;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Object Creation
        ContactController controller = new ContactController();
        ContactView view = new ContactView();

        int choice;

        do {

            // Display Menu
            view.menu();

            // Get Choice
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ADD CONTACT
                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    controller.addContact(name, phone);

                    break;

                // SEARCH CONTACT
                case 2:

                    System.out.print("Enter Name To Search: ");
                    String searchName = sc.nextLine();

                    controller.searchContact(searchName);

                    break;

                // DELETE CONTACT
                case 3:

                    System.out.print("Enter Name To Delete: ");
                    String deleteName = sc.nextLine();

                    controller.deleteContact(deleteName);

                    break;

                // UPDATE NUMBER
                case 4:

                    System.out.print("Enter Name: ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter New Phone Number: ");
                    String newPhone = sc.nextLine();

                    controller.updateNumber(updateName, newPhone);

                    break;

                // EXIT
                case 5:

                    System.out.println("Thank You...");
                    System.out.println("Program Exited");

                    break;

                // INVALID CHOICE
                default:

                    System.out.println("Invalid Choice");
                    System.out.println("Please Enter Correct Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}