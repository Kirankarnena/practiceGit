import java.util.Scanner;

class Person {
    String name;
    int age;
    String city;

    public Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }
}

public class PersonSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create an array to store person details
        Person[] persons = new Person[2]; // You can change the size as needed

        // Input details of persons
        for (int i = 0; i < persons.length; i++) {
            System.out.println("Enter details for person " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = scanner.next();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            System.out.print("City: ");
            String city = scanner.next();

            persons[i] = new Person(name, age, city);
        }

        // Input the name to search for
        System.out.print("Enter the name to search for: ");
        String searchName = scanner.next();

        // Perform linear search
        boolean found = false;
        for (int i = 0; i < persons.length; i++) {
            if (persons[i].name.equalsIgnoreCase(searchName)) {
                System.out.println("Person found at index " + i);
                System.out.println("Name: " + persons[i].name);
                System.out.println("Age: " + persons[i].age);
                System.out.println("City: " + persons[i].city);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Person with name " + searchName + " not found.");
        }
    }
}

