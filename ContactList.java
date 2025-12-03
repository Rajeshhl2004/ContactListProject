
import java.util.Scanner;



import java.util.ArrayList;
import java.util.Collections;

class ContactList{
    ArrayList<Detail> contacts = new ArrayList<>();
    ArrayList<Detail> deleted = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    void addNumber(){
        System.out.print("Name : ");
        String name = sc.nextLine();
        System.out.print("Number : ");
        String number = sc.nextLine();

        Detail d = new Detail(name, number);

        contacts.add(d);
        System.out.println("Contact saved sucessfully!");
        System.out.println();
    }

    void deleteNumber(){
        System.out.print("Enter name to delete : ");
        String name = sc.nextLine();

        boolean found = false;
        for(int i = 0 ; i < contacts.size();i++){
            Detail d = contacts.get(i);

            if(d.name.equalsIgnoreCase(name)){
                found = true;
                contacts.remove(i);
                deleted.add(d);
                System.out.println("contact deted sucessfully!");
                break;
            }
        }
        if(!found){
            System.out.println("Contact not found!");
            return;
        }
    }

    void viewDeleteNumber(){
        boolean found = false;
        for(int i = 0 ; i <deleted.size();i++){
            Detail d = deleted.get(i);
            found = true;
            
            System.out.println(d.name+"\n"+d.number+"\n");
            System.out.println();
            
        }
        if(!found){
            System.out.println("This contact is not thire in deted contact!");
            return;
        }
    }

    void listOfContacts(){
        Collections.sort(contacts, (a,b) -> a.name.compareToIgnoreCase(b.name));
        System.out.println("/---contactList----/ \n");
        
        for(int i = 0 ; i<contacts.size();i++){
            
            Detail ca = contacts.get(i);
        
            System.out.print(ca.name+"\n"+ca.number+"\n");
            System.out.println();
            
        }
        
        
    }

    void searchContacts(){

        System.out.print("Enter the name to search contact  Details: ");
        
        String name = sc.nextLine();

        boolean found = false;
        for(Detail d : contacts){
            if(d.name.equalsIgnoreCase(name)){
                found = true;
                System.out.print("Details of "+d.name+" his number is "+d.number);
                System.out.println();
                break;
            }
        }
        if(!found){
            System.out.println("Name not found!");
            return;
        }
    }

    
}