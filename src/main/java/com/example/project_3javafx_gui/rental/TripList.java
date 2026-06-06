package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.Date;
import com.example.project_3javafx_gui.util.List;
import com.example.project_3javafx_gui.util.Sort;

/**
 * This class implements a list of completed trip objects,
 * and sorts the trips where the last item of the list is the
 * most recently completed trip, and the front of
 * the list is the oldest trip. This class also
 * contains print method for displaying
 * trip cost for each department
 *
 * @author Elliot Silva (es1242) & Sebastian Clarke (sbc117)
 */
public class TripList extends List<Trip> {
    private final int MAX_TRIP_SIZE = 5000;
    
    /**
     * General constructor for a TripList
     */
    public TripList() {
        super();
    }

    /**
     * Gets a department full name based off the department enum
     * @param dept the department
     * @return the string representation of the department
     */
    private String getDeptFullName(Department dept) {
        return switch (dept) {
            case BAIT -> "Business Analytics and Information Technology";
            case EE -> "Electrical Engineering";
            case ITI -> "Information Technology and Informatics";
            case CS -> "Computer Science";
            case MATH -> "Mathematics";
            default -> dept.toString();
        };
    }

    /**
     * Helper method to format currency with 2 decimals and comma separators
     * @param value the double value being formatted
     * @return the string version
     */
    private String formatCharge(double value) {
        return String.format("%,.2f", value);
    }

    /**
     * Prints out each completed trip object in order from the oldest first to most recent.
     * @param triplist the tripList being printed
     */
    public String[] print(TripList triplist) {
        String[] tripArray = new String[MAX_TRIP_SIZE];
        
        Sort.printTripListSort(triplist);
        int i = 0;
        for (Trip t : triplist) {
            tripArray[i] = t.toString();
            i++;
        }
        
        return tripArray;
    }

    /**
     * print the cost report by department.
     * @param triplist the triplist being printed
     */
    public String[] printCharges(TripList triplist) {
        String[] tripArray = new String[MAX_TRIP_SIZE];
        int index = 0;

        // sort trips by department first
        Sort.sortTripByDepartment(triplist);
        Department currentDept = null;
        double deptTotal = 0.0;

        //iterate through trip list
        for (int i = 0; i < triplist.size(); i++) {

            Trip trip = triplist.get(i);
            Booking booking = trip.getBooking();
            Vehicle vehicle = booking.getVehicle();
            Employee employee = booking.getEmployee();
            Department dept = employee.getDept();

            // check if a new department section
            if (currentDept == null || dept != currentDept) {

                // before next department,
                // print the total charges for the previous department
                if (currentDept != null) {
                    tripArray[index++] = ("  <*>Department total: $ " + formatCharge(deptTotal));
                }

                currentDept = dept;
                deptTotal = 0.0;
                tripArray[index++] = ("--" + getDeptFullName(currentDept) + "--");
            }

            int milesUsed = trip.getEndMileage() - trip.getBeginMileage();
            double charge = vehicle.charge(milesUsed);
            double surcharge = vehicle.surcharge(milesUsed, trip.isSurcharge());
            double total = charge + surcharge;
            deptTotal += total;

            tripArray[index++] = ("\t" + trip.toString());
            tripArray[index++] = ("\t\t[charge: $" + formatCharge(charge) + "]");

            //check for surcharge
            if (surcharge > 0)
                tripArray[index++] = (" [surcharge: $" + formatCharge(surcharge) + "]");

            else
                tripArray[index++] = (" [surcharge: no]");

            tripArray[index++] = (" [total charge: $ " + formatCharge(total) + "]");
        }

        // before next department,
        // print the total charges for the previous department
        if (currentDept != null) {
            tripArray[index++] = ("  <*>Department total: $ " + formatCharge(deptTotal));
        }

        return tripArray;
    }

    /**
     * Testbed main for triplist
     * @param args arguments
     */
    public static void main(String[] args) {

        Fleet fleet = new Fleet();

        // Add vehicles in random order

        fleet.add(new Truck("34123X", new Date(3, 29, 2010), Make.HONDA, 51010, Campus.Cook));

        fleet.add(new Sedan("67155S", new Date(3, 1, 2010), Make.CHEVY, 101230, Campus.Cook));
        fleet.add(new Utility("50682D", new Date(9, 5, 2000), Make.CHEVY, 121305, Campus.Cook));
        fleet.add(new Utility("58718D", new Date(9, 5, 2014), Make.FORD, 121305, Campus.Newark));
        fleet.add(new Utility("57373D", new Date(11, 8, 2012), Make.HONDA, 121305, Campus.Camden));

        Reservation bookings = new Reservation();

        Date bookBegin1 = new Date(9,10,2025);
        Date bookBegin2 = new Date(10,15,2025);
        Date bookEnd1 = new Date(10,18,2025);
        Date bookEnd2 = new Date(10,19,2020);

        Booking b1 = new Booking();
        Booking b2 = new Booking();
        Booking b3 = new Booking();
        b1.setBegin(bookBegin1);
        b1.setEnd(bookEnd1);
        b2.setBegin(bookBegin2);
        b2.setEnd(bookEnd2);
        b3.setBegin(bookBegin1);
        b3.setEnd(bookEnd1);

        b1.setEmployee(Employee.LIM);
        b2.setEmployee(Employee.LIM);
        b3.setEmployee(Employee.KAUR);
        b1.setVehicle(fleet.get(0));
        b2.setVehicle(fleet.get(1));
        b3.setVehicle(fleet.get(1));
        b1.setDropOff(Campus.Newark);
        b2.setDropOff(Campus.Camden);
        b3.setDropOff(Campus.Camden);

        bookings.add(b1);

        bookings.add(b2);
        bookings.add(b1);
        bookings.add(b1);

        TripList triplist = new TripList();

        Trip trip1 = new Trip(b1, 1000, 33, true);
        Trip trip2 = new Trip(b2, 50, 33, true);
        Trip trip3 = new Trip(b3, 50, 22, true);


        triplist.add(trip1);
        triplist.add(trip2);
        triplist.add(trip3);

        //triplist.printCharges(triplist);
        triplist.print(triplist);
    }
}
