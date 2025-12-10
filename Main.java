import java.util.Scanner;
public class Main {
    static class Pet {
        private String name;
        private String type;
        private int age;

        public Pet(String name, String type, int age) {
            this.name = name;
            this.type = type;
            this.age = age;
        }

        public void displayInfo() {
            System.out.println("Pet Name: " + name);
            System.out.println("Pet Type: " + type);
            System.out.println("Pet Age: " + age);
        }

        public void birthday() {
            age++;
        }

        public static void main(String[] args) {
            Pet pet1 = new Pet("Mthil Patel", "Dog", 3);
            Pet pet2 = new Pet("Whiskers", "Cat", 2);

            System.out.println("Initial Info:");
            pet1.displayInfo();
            pet2.displayInfo();

            pet1.birthday();
            pet2.birthday();

            System.out.println("After Birthdays:");
            pet1.displayInfo();
            pet2.displayInfo();
        }
    }
}