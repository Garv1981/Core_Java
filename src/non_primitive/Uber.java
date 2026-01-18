package non_primitive;

import java.util.Scanner;

public class Uber {

    void ride() {
        System.out.println("Uber ride booked");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter choice:");
        System.out.println("1. Mini");
        System.out.println("2. Sedan");
        System.out.println("3. Luxury");

        int choice = sc.nextInt();

        Uber u;  

        if (choice == 1) {
            u = new Mini();
        } else if (choice == 2) {
            u = new Sedan();
        } else if (choice == 3) {
            u = new Luxury();
        } else {
            System.out.println("Invalid choice");
            return;
        }

        u.ride();   
        
    }
}

class Mini extends Uber {
    void ride() {
        System.out.println("Mini ride booked");
    }
}

class Sedan extends Uber {
    void ride() {
        System.out.println("Sedan ride booked");
    }
}

class Luxury extends Uber {
    void ride() {
        System.out.println("Luxury ride booked");
    }
}
