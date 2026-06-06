package com.example.project_3javafx_gui.util;


import com.example.project_3javafx_gui.rental.*;

/**
 * Sorting class to aid with sorting for
 * fleet, reservation, and tripList print commands.
 *
 * @author Sebastian Clarke (sbc117)
 */
public class Sort {

    /**
     * helper method to check if two bookings are from the same department
     *
     * @param booking1 the first booking object to compare
     * @param booking2 the second booking object to compare
     * @return The integer variable departmentCheck, which holds the
     * result of booking1 and booking2 department comparison, is returned
     * if bookings have different departments. If departments are the same,
     * return the integer result of booking1 and booking2 employee
     * enum name comparison
     */
    private static int departmentCheck(Booking booking1, Booking booking2) {

        // compare if bookings belong to same department
        //if departmentCheck is not 0. then the bookings belong to different departments
        int departmentCheck = booking1.getEmployee().getDept()
                .compareTo(booking2.getEmployee().getDept());

        //if the bookings have different departments, then they will be sorted by department
        if (departmentCheck != 0) {
            return departmentCheck;
        }

        // if departments are the same, then the sort will sort by employees,
        //  within the same department
        return booking1.getEmployee().compareTo(booking2.getEmployee());
    }

    /**
     * Helper method for printFleetByCampusSort
     * compare two vehicles based on campus city, then make, then obtained date.
     * @param v1 first vehicle to compare
     * @param v2 second vehicle to compare
     * @return negative integer if v1 < v2, positive integer if v1 > v2,
     * or 0 if both vehicles are equal
     */
    private static int compareVehicles(Vehicle v1, Vehicle v2) {

        // compare by campus city
        int campusCompare = v1.getCampus().getCity().compareTo(v2.getCampus().getCity());
        if (campusCompare != 0) return campusCompare;

        // compare by make
        int makeCompare = v1.getMake().compareTo(v2.getMake());
        if (makeCompare != 0) return makeCompare;

        // compare by obtained date
        return v1.getObtained().compareTo(v2.getObtained());
    }

    /**
     * Helper method for printReservationByCampusSort()
     * compare two bookings by the city, vehicle plate,
     * then beginning date (oldest first).
     * @param b1 first booking to compare
     * @param b2 second booking to compare
     * @return negative integer if b1 < b2, positive integer if b1 > b2,
     * or 0 if both bookings are equal
     */
    private static int compareBookings(Booking b1, Booking b2) {

        // compare city location of the vehicle’s campus
        int cityCompare = b1.getVehicle().getCampus().getCity()
                .compareTo(b2.getVehicle().getCampus().getCity());
        if (cityCompare != 0) return cityCompare;

        // compare by vehicle license plate
        int plateCompare = b1.getVehicle().getPlate()
                .compareTo(b2.getVehicle().getPlate());
        if (plateCompare != 0) return plateCompare;

        // compare by beginning date (earlier date first)
        return b1.getBegin().compareTo(b2.getBegin());
    }

    /**
     * Helper method for sortTripByDepartment
     * Compares two trips by the department of the employee who made the booking.
     * @param t1 the first trip to compare
     * @param t2 the second trip to compare
     * @return negative integer if t1's department < t2's department,
     * positive integer if t1's department > t2's department,
     * or 0 if both trips belong to the same department
     */
    private static int compareTripByDepartment(Trip t1, Trip t2) {

        Department dept1 = t1.getBooking().getEmployee().getDept();
        Department dept2 = t2.getBooking().getEmployee().getDept();

        // Compare enum names alphabetically
        return dept1.name().compareTo(dept2.name());
    }

    /**
     * Compare two trips by their ending date (oldest date first).
     * @param t1 first trip to compare
     * @param t2 second trip to compare
     * @return negative integer if t1 ends before t2,
     * positive integer if t1 ends after t2,
     * or 0 if both trips end on the same date
     */
    private static int compareTrips(Trip t1, Trip t2) {

        Date end1 = t1.getBooking().getEnd();
        Date end2 = t2.getBooking().getEnd();

        return end1.compareTo(end2);
    }

    /**
     * Sort the vehicle list by campus city, then make, then obtained date.
     * @param fleet fleet to sort
     *
     */
    public static void printFleetByCampusSort(List<Vehicle> fleet) {
        int n = fleet.size();

        for (int i = 1; i < n; i++) {
            Vehicle temp = fleet.get(i);
            int j = i - 1;

            // Shift vehicles greater than temp
            while (j >= 0 && compareVehicles(fleet.get(j), temp) > 0) {
                fleet.set(j + 1, fleet.get(j));
                j--;
            }

            fleet.set(j + 1, temp);
        }
    }

    /**
     * sorts bookings ordered by the city location of the campus,
     * then by license plate, then by beginning dates.
     * @param reservation reservation list to sort
     */
    public static void printReservationByCampusSort(Reservation reservation) {

        int n = reservation.size();

        for (int i = 1; i < n; i++) {
            Booking temp = reservation.get(i);
            int j = i - 1;

            // shift bookings greater than temp
            while (j >= 0 && compareBookings(reservation.get(j), temp) > 0) {
                reservation.set(j + 1, reservation.get(j));
                j--;
            }

            reservation.set(j + 1, temp);
        }
    }

    /**
     * insertion sort helper function
     * ordered by department, then employee
     * @param reservation reservation list to sort
     */
    public static void sortReservationByDepartment(Reservation reservation) {

        for (int i = 0; i < reservation.size(); i++) {

            Booking tempBooking = reservation.get(i); //storage booking object to perform sort swaps
            int j = i - 1;

            //if departments are different, sort by department
            //if departments are equal, sort by employee
            while (j >= 0 && departmentCheck(reservation.get(j), tempBooking) > 0) {

                reservation.set(j + 1, reservation.get(j));
                j = j - 1;
            }

            // insert tempBooking in new position
            reservation.set(j + 1, tempBooking);
        }
    }

    /**
     * Sort the given TripList by plate, then trip end date.
     * @param triplist trip list to sort
     */
    public static void printTripListSort(List<Trip> triplist) {

        for (int i = 0; i < triplist.size() - 1; i++) {

            for (int j = i + 1; j < triplist.size(); j++) {

                Trip t1 = triplist.get(i);
                Trip t2 = triplist.get(j);

                // Compare by license plate
                String plate1 = t1.getBooking().getVehicle().getPlate();
                String plate2 = t2.getBooking().getVehicle().getPlate();

                int plateCompare = plate1.compareTo(plate2);

                boolean swap = false; //boolean swap flag

                if (plateCompare > 0) {
                    swap = true;
                } else if (plateCompare == 0) {

                    // if plates are equal, compare by end date
                    Date end1 = t1.getBooking().getEnd();
                    Date end2 = t2.getBooking().getEnd();

                    if (end1.compareTo(end2) > 0) {
                        swap = true;
                    }
                }

                if (swap) {

                    // swap trips
                    triplist.set(i, t2);
                    triplist.set(j, t1);
                }
            }
        }
    }

    /**
     * sort trip list by department, then employees
     * @param triplist trip list to sort
     */
    public static void sortTripByDepartment(TripList triplist) {
        int n = triplist.size();

        for (int i = 1; i < n; i++) {
            Trip temp = triplist.get(i);
            int j = i - 1;

            // Shift trips that come after temp in sorted order
            while (j >= 0 && compareTripByDepartment(triplist.get(j), temp) > 0) {
                triplist.set(j + 1, triplist.get(j));
                j--;
            }

            triplist.set(j + 1, temp);
        }
    }
}




//    public static void main(String[] args) {
//
//        Fleet fleet = new Fleet();
//
//        // Add vehicles in random order
//
//        fleet.add(new Truck("34123X", new Date(3, 29, 2010),
//                Make.HONDA, 51010, Campus.Cook));
//
//        fleet.add(new Sedan("67155S", new Date(3, 1, 2010),
//                Make.CHEVY, 101230, Campus.Cook));
//        fleet.add(new Utility("50682D", new Date(9, 5, 2000),
//                Make.CHEVY, 121305, Campus.Cook));
//        fleet.add(new Utility("58718D", new Date(9, 5, 2014),
//                Make.FORD, 121305, Campus.Newark));
//        fleet.add(new Utility("57373D", new Date(11, 8, 2012),
//                Make.HONDA, 121305, Campus.Camden));
//
//        printFleetByCampusSort(fleet);
//
//
//        Reservation bookings = new Reservation();
//
//        Date bookBegin1 = new Date(9,10,2025);
//        Date bookBegin2 = new Date(10,15,2025);
//        Date bookEnd1 = new Date(10,18,2025);
//        Date bookEnd2 = new Date(10,19,2020);
//
//        Booking b1 = new Booking();
//        Booking b2 = new Booking();
//        Booking b3 = new Booking();
//        b1.setBegin(bookBegin1);
//        b1.setEnd(bookEnd1);
//        b2.setBegin(bookBegin2);
//        b2.setEnd(bookEnd2);
//        b3.setBegin(bookBegin1);
//        b3.setEnd(bookEnd1);
//
//        b1.setEmployee(Employee.LIM);
//        b2.setEmployee(Employee.LIM);
//        b3.setEmployee(Employee.KAUR);
//        b1.setVehicle(fleet.get(0));
//        b2.setVehicle(fleet.get(1));
//        b3.setVehicle(fleet.get(1));
//        b1.setDropOff(Campus.Newark);
//        b2.setDropOff(Campus.Camden);
//        b3.setDropOff(Campus.Camden);
//
//        bookings.add(b1);
//
//        bookings.add(b2);
//        bookings.add(b1);
//        bookings.add(b1);
//
//        printReservationByCampusSort(bookings);
//
//        TripList triplist = new TripList();
//
//        Trip trip1 = new Trip(b1, 1000, 33, true);
//        Trip trip2 = new Trip(b2, 50, 33, true);
//        Trip trip3 = new Trip(b3, 50, 22, true);
//
//
//        triplist.add(trip1);
//        triplist.add(trip2);
//        triplist.add(trip3);
//
//        sortTripByDepartment(triplist);
//    }