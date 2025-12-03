

import java.util.Scanner;

class Contact{
    public static void main(String[] args) {
        
        ContactList ca = new ContactList();

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1. Add contacts");
            System.out.println("2. delete contact");
            System.out.println("3. view contact list");
            System.out.println("4. view deleted contacts");
            System.out.println("5. search Contacts");
            System.out.println("6. exit");

            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch(choice){
                case 1 :
                    ca.addNumber();
                    break;
                case 2 :
                    ca.deleteNumber();
                    break;
                case 3 :
                    ca.listOfContacts();
                    break;
                case 4 :
                    ca.viewDeleteNumber();
                    break;
                case 5 :
                    ca.searchContacts();
                    break;
                case 6 :
                    return;
                default :
                    System.out.println("Invalid Choice!");
                    break;

            }

        }
    }
}