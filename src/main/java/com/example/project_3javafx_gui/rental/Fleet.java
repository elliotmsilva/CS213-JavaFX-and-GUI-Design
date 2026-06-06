package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.Date;
import com.example.project_3javafx_gui.util.List;
import com.example.project_3javafx_gui.util.Sort;

import java.util.Scanner;

/**
 * Class defining a Fleet object. Extends List<Vehicle>, creating a vehicle list
 * fleet that holds the list of vehicles present in the fleet
 *
 * @author Sebastian Clarke
 */
public class Fleet extends List<Vehicle> {

    private int MAX_FLEET_SIZE = 5000;

    /**
     * Returns a make from the Make enumerator based off the input string
     * @param token the make to be turned into a Make object
     * @return returns the Make object
     */
    private Make toMake(String token){
        String makeName = token.toUpperCase();

        switch (makeName) {
            case "FORD": return Make.FORD;
            case "CHEVY": return Make.CHEVY;
            case "TOYOTA": return Make.TOYOTA;
            case "HONDA": return Make.HONDA;
            default: return null;
        }
    }

    /**
     * Returns a campus from the Campus enum based off of the input string
     * @param token the campus as a string
     * @return the campus enum object
     */
    private Campus toCampus(String token){
        switch (token) {
            case "Livingston", "livingston", "LIVINGSTON": return Campus.Livingston;
            case "Busch", "busch", "BUSCH": return Campus.Busch;
            case "Cook", "cook", "COOK": return Campus.Cook;
            case "Camden", "camden", "CAMDEN": return Campus.Camden;
            case "Newark", "newark", "NEWARK": return Campus.Newark;
            default: return null;
        }
    }

    /**
     * Creates a vehicle (sedan, utility, truck) based off the plate and the additional fields
     * @param plate the plate of the vehicle, in which the last character determines the type of vehicle
     * @param obtained the day the vehicle was obtained
     * @param make the make of the vehicle
     * @param mileage the current mileage on the vehicle
     * @param campus the campus the vehicle is currently located
     * @return the newly created vehicle object
     */
    private Vehicle createVehicle(String plate, Date obtained, Make make, int mileage, Campus campus){
        char plateIdentifier = plate.charAt(5);
        Vehicle vehicle = null;

        if(plateIdentifier == 'S'){
            vehicle = new Sedan(plate, obtained, make, mileage, campus);

        } else if (plateIdentifier == 'D'){
            vehicle = new Utility(plate, obtained, make, mileage, campus);

        } else if (plateIdentifier == 'X'){
            vehicle = new Truck(plate, obtained, make, mileage, campus);
        }

        return vehicle;
    }

    /**
     * Default fleet constructor, initialize the generic list
     */
    public Fleet() {
        super();
    }

    /**
     * print the list of vehicles, ordered by the city location of the campus, then by make, then by
     * date obtained
     * @param fleet target fleet list to print
     */
    public String[] print(Fleet fleet){
        String[] fleetArray = new String[MAX_FLEET_SIZE];

        Sort.printFleetByCampusSort(fleet);
        int i = 0;
        for (Vehicle v : fleet) {
            fleetArray[i] = v.toString();
            i++;
        }

        return fleetArray;
    }

    /**
     * Loads a file and adds all the vehicle objects within. It is assumed these are properly formatted, and
     * in the format "plate dateobtained make mileage campus"
     * @param scanner contains the file object to be read from
     * @return the number of vehicles added to the fleet
     */
    public Vehicle[] load(Scanner scanner){
        Vehicle[] loadedFleet = new Vehicle[MAX_FLEET_SIZE];
        int index = 0;

        while (scanner.hasNextLine()){
            String input = scanner.nextLine();
            if(input.isEmpty()) continue;

            String[] tokens = input.split("\\s+"); //ignore white space
            String plate = tokens[0];
            String[] dateObtained = tokens[1].split("/");
            int month = Integer.parseInt(dateObtained[0]);
            int day = Integer.parseInt(dateObtained[1]);
            int year = Integer.parseInt(dateObtained[2]);
            Date obtained = new Date (month, day, year);
            Make make = toMake(tokens[2]);
            int mileage = Integer.parseInt(tokens[3]);
            Campus campus = toCampus(tokens[4]);

            Vehicle vehicle = createVehicle(plate, obtained, make, mileage, campus);
            if(!this.contains(vehicle)) {
                this.add(vehicle);
                loadedFleet[index] = vehicle;
                index++;
            }
        }

        return loadedFleet;
    }

    /**
     * Testbed main for fleet.java
     * @param args arguments
     */
    public static void main (String[] args){

        Fleet fleet = new Fleet();

        Date obtained = new Date(6,12,2004);
        Date obtained2 = new Date(6,12,2010);

        Vehicle car1 = new Sedan("58718D", obtained, Make.CHEVY, 12000, Campus.Livingston);
        Vehicle car2 = new Sedan("58719D", obtained2, Make.TOYOTA, 8000, Campus.Busch);

        Date bookBegin1 = new Date(7,20,2004);
        Date bookBegin2 = new Date(7,20,2004);

        Date bookEnd1 = new Date(7,30,2004);
        Date bookEnd2 = new Date(7,30,2004);

        Booking booking1 = new Booking();
        Booking booking2 = new Booking();

        fleet.add(car1);
        fleet.add(car2);

        fleet.print(fleet);


//        booking1.setVehicle(Car1);
//        booking2.setVehicle(Car2);
//
//        booking1.setBegin(bookBegin1);
//        booking1.setEnd(bookEnd1);
//
//        booking2.setBegin(bookBegin2);
//        booking2.setEnd(bookEnd2);
//
//        booking1.setEmployee(Employee.PATEL);
//        booking2.setEmployee(Employee.PATEL);
//
//
//        fleet.add(Car1);
//        fleet.add(Car2);
//        fleet.add(Car3);
//        fleet.add(Car3);
//
//        System.out.println("\nPRE REMOVE:");
//        fleet.printByMake();
//        System.out.println("VEHICLE COUNT: " + fleet.getSize());
//        System.out.println("\n~~~~~~~~~~~~~~~~~~~");
//
//        System.out.println("FIND CAR: " + fleet.find(Car2));
//
//        fleet.remove(Car2);
//        System.out.println("FIND CAR:   " + fleet.find(Car2));
//        System.out.println("\nPOST REMOVE:");
//        fleet.printByMake();
//
//        System.out.println("VEHICLE COUNT: " + fleet.getSize());

    }
}