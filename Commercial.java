package midtermexam;

import java.util.Scanner;

public class Commercial extends Building {

    public Commercial(String siding) {
        super(siding);
    }

    public void calculateTotal(double room1, double room2, double room3) {
        double total = room1 + room2 + room3;
        setSquareFeet(total);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("HOUSE INFORMATION");
        System.out.print("Enter house siding: ");
        String houseSiding = input.nextLine();

        House house = new House(houseSiding);

        System.out.print("Enter size of living room: ");
        double livingRoom = input.nextDouble();

        System.out.print("Enter size of kitchen: ");
        double kitchen = input.nextDouble();

        System.out.print("Enter size of dining room: ");
        double dining = input.nextDouble();

        System.out.print("Enter size of bedroom: ");
        double bedroom = input.nextDouble();

        house.calculateTotal(livingRoom, kitchen, dining, bedroom);

        input.nextLine();

        System.out.println("\nCOMMERCIAL BUILDING INFORMATION");
        System.out.print("Enter commercial building siding: ");
        String commercialSiding = input.nextLine();

        Commercial commercial = new Commercial(commercialSiding);

        System.out.print("Enter size of room 1: ");
        double room1 = input.nextDouble();

        System.out.print("Enter size of room 2: ");
        double room2 = input.nextDouble();

        System.out.print("Enter size of room 3: ");
        double room3 = input.nextDouble();

        commercial.calculateTotal(room1, room2, room3);

        System.out.println("\nRESULTS");
        System.out.println("House siding: " + house.getSiding());
        System.out.println("House total square feet: " + house.getSquareFeet());

        System.out.println("Commercial siding: " + commercial.getSiding());
        System.out.println("Commercial total square feet: " + commercial.getSquareFeet());

        input.close();
    }
}