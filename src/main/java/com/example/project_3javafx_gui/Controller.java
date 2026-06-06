package com.example.project_3javafx_gui;

import com.example.project_3javafx_gui.rental.*;
import com.example.project_3javafx_gui.util.Date;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.ResourceBundle;
import java.util.Scanner;

/**
 * Controller for the Vehicle Management System GUI
 * @author Elliot Silva and Sebastian Clarke
 */
public class Controller implements Initializable {
    @FXML
    private RadioButton rButtonFord, rButtonToyota, rButtonChevy, rButtonHonda;

    @FXML
    private TextArea text_outputfield;

    @FXML
    private TextField plateTextField, tf_writenewmileage_return, mileageTextField;

    @FXML
    private Button b_printfleet, b_loadfleetfromfile_reservation, b_completetrip;

    @FXML
    private ComboBox<String> cb_printreservations, cb_printcompletedtrips,
            cb_pickvehiclefromfleet_return, cb_pickvehiclefromfleet_resevation;

    private ObservableList<String> vehicles = FXCollections.observableArrayList();

    @FXML
    private ChoiceBox<Employee> employeeChoiceBox;

    @FXML
    private ChoiceBox<Campus> campusChoiceBox, cb_pickcampus_reservation;

    @FXML
    private Employee[] employees = Employee.values();

    @FXML
    private Campus[] campuses = Campus.values();

    @FXML
    private DatePicker obtainDatePicker, dp_pickendingdate_return,  beginningDatePicker, endingDatePicker;

    @FXML
    private ToggleGroup makeGroup;

    private static final int BEFORE = -1;
    private static final int AFTER = 1;
    private static final int SAME = 0;
    private static final int THREE_MONTHS = 3;
    private static final int SEVEN_DAYS = 7;
    private static final int HOURS_IN_DAY = 24;
    private static final int MINUTES_IN_HOUR = 60;
    private static final int SECONDS_IN_MINUTE = 60;
    private static final int MS_IN_SECOND = 1000;

    private final Reservation reservation;
    private final Fleet fleet;
    private final TripList tripList;

    /**
     * Creates a Controller object to run the software on.
     */
    public Controller() {
        this.fleet = new Fleet();
        this.reservation = new Reservation();
        this.tripList = new TripList();
    }

    /**
     * Initialize the scene, and adds list items to combo boxes.
     * @param url url
     * @param resourceBundle resourcebundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        //add employee enums to employeechoicebox
        for (Employee e : employees) {
            employeeChoiceBox.getItems().add(e);
        }

        //add campus enums to campuschoicebox
        for (Campus c : campuses) {
            campusChoiceBox.getItems().add(c);
            cb_pickcampus_reservation.getItems().add(c);
        }

        cb_printreservations.getItems().addAll("by department/employee (PD)", "by location/plate/beginning date (PR)");
        cb_printcompletedtrips.getItems().addAll("by plate/ending date (PT)", "cost report by department (PC)");
        cb_pickvehiclefromfleet_return.setItems(vehicles);
        cb_pickvehiclefromfleet_resevation.setItems(vehicles);
    }

    /**
     * If the input is invalid, throw this exception
     */
    public static class InvalidInputException extends Exception {
        public InvalidInputException(String message) {
            super(message);
        }
    }

    /**
     * Receives a string in mm/dd/yyyy format and parses it into a date object.
     * @param token the date as a string
     * @return a date object based off the input token
     */
    private Date parseDate(String token){
        String[] split = token.split("/");

        int month = Integer.parseInt(split[0]);
        int day = Integer.parseInt(split[1]);
        int year = Integer.parseInt(split[2]);

        return new Date(month, day, year);
    }

    /**
     * Compares the parameter date against today's date and returns if the
     * param date is in the after (ahead of today), in the before (before today),
     * or the same date as today.
     *
     * @param date the date being compared against today's date
     * @return future if date is ahead of today, past is date is before today,
     *         same if they are the same date
     */
    private int compareToday(Date date){
        Date today = getToday();
        if (date.compareTo(today) > SAME){
            return AFTER;
        }
        else if (date.compareTo(today) < SAME){
            return BEFORE;
        }
        return SAME;
    }

    /**
     * Collects today's instance from the Calendar Java class and
     * turns it into a date object.
     *
     * @return the current date as a Date object
     */
    private static Date getToday(){
        Calendar today = Calendar.getInstance();

        int month = today.get(Calendar.MONTH) + 1; //calendar class begins with jan=0, +1 to amend
        int day = today.get(Calendar.DAY_OF_MONTH);
        int year = today.get(Calendar.YEAR);

        return new Date(month, day, year);
    }

    /**
     * Determines if the parameter date is over 3 months from today
     * @param date the date being checked
     * @return returns true if the date is 3+ months away, false otherwise
     */
    private static boolean isThreeMonthsFromToday(Date date){
        Calendar futureToday = Calendar.getInstance();
        futureToday.add(Calendar.MONTH, THREE_MONTHS);

        Date threeMonthsAway = new Date(futureToday.get(Calendar.MONTH) + 1,
                futureToday.get(Calendar.DAY_OF_MONTH),
                futureToday.get(Calendar.YEAR));

        return date.compareTo(threeMonthsAway) >= AFTER;
    }

    /**
     * Checks if an ending date is within seven days from the beginning date,
     * by turning both into Calendar objects and computing the difference after
     * converting both dates into milliseconds and subtracting them to see
     * if the difference is over seven days.
     *
     * @param begin the beginning date
     * @param end the ending date
     * @return true if the dates differ by 7+ days, false otherwise
     */
    private boolean isSevenDaysFromDate(Date begin, Date end){
        Calendar beginC = Calendar.getInstance();
        beginC.set(begin.getYear(), (begin.getMonth() - 1), begin.getDay(), 0, 0, 0);
        Calendar endC = Calendar.getInstance();
        endC.set(end.getYear(), (end.getMonth() - 1), end.getDay(), 0, 0, 0);

        long differenceMilliseconds = endC.getTimeInMillis() - beginC.getTimeInMillis();
        long differenceDays = differenceMilliseconds / (HOURS_IN_DAY * MINUTES_IN_HOUR
                * SECONDS_IN_MINUTE * MS_IN_SECOND);

        return differenceDays >= SEVEN_DAYS;
    }

    /**
     * Checks if mileage is valid or not.
     * @param mileage the mileage being checked
     * @return true if above 0 (real number), false otherwise
     */
    private boolean isValidMileage(int mileage){
        return mileage > 0;
    }

    /**
     * Finds a vehicle object in the fleet vehicles list by its license plate.
     * @param plate the plate being searched for
     * @return the vehicle object with that license plate
     */
    private Vehicle getVehicleFromFleet(String plate){
        for (int i = 0; i < fleet.size(); i++){
            if(fleet.get(i).getPlate().equals(plate)){
                return fleet.get(i);
            }
        }
        return null;
    }

    /**
     * Gets a booking from the reservation list by comparing the plate, and begin/end dates. The beginning
     * date may be null for some calls of this method, but comparison with the end date takes care of this
     * possible exception.
     *
     * @param plate the plate of the vehicle of a booking in the booking list to be found
     * @param begin the beginning date of the booking in the booking list to be found
     * @param end the ending date of the booking in the booking list to be found
     * @return the booking object that has the 3 criteria listed
     */
    private Booking getBookingFromReservation(String plate, Date begin, Date end){
        if(reservation.isEmpty()){
            return null;
        }

        for(int i = 0; i < reservation.size(); i++){
            if(reservation.get(i).getVehicle().getPlate().equals(plate)
                    && (reservation.get(i).getBegin().equals(begin) || begin==null)
                    && reservation.get(i).getEnd().equals(end)){
                return reservation.get(i);
            }
        }
        return null;
    }

    /**
     * Checks if the bookings list currently contains a vehicle object
     * @param vehicle the vehicle being checked if it's in the bookings list
     * @return true if it is, false otherwise
     */
    private boolean reservationHasVehicle(Vehicle vehicle){
        for (int i = 0; i < reservation.size(); i++){
            if(reservation.get(i).getVehicle().equals(vehicle)){
                return true;
            }
        }
        return false;
    }

    /**
     * Finds the earliest ending date in the reservation's booking list
     * @return the earliest end date in the booking list
     */
    private Date findEarliestEndDate(){
        //if bookings list is empty, no earliest date exists
        if (reservation.isEmpty()){
            return null;
        }

        //start at the beginning of the reservations
        Date date = reservation.get(0).getEnd();
        for (int i = 0; i < reservation.size(); i++){

            //if booking end date is earlier than date, update
            if(reservation.get(i).getEnd().compareTo(date) <= BEFORE){
                date = reservation.get(i).getEnd();
            }
        }

        return date;
    }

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
     * Returns an employee from the Employee enumerator based off the input string
     * @param token the employee name to be turned into an Employee object
     * @return returns the Employee object
     */
    private Employee toEmployee(String token){
        String employeeName = token.toUpperCase();

        switch (employeeName) {
            case "PATEL": return Employee.PATEL;
            case "LIM": return Employee.LIM;
            case "ZIMNES": return Employee.ZIMNES;
            case "HARPER": return Employee.HARPER;
            case "KAUR": return Employee.KAUR;
            case "TAYLOR": return Employee.TAYLOR;
            case "RAMESH": return Employee.RAMESH;
            case "CERAVOLO": return Employee.CERAVOLO;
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
     * Helper method for bookVehicle(), computes the criteria 1-4 about ensuring the dates
     * provided are able to be booked.
     *
     * @param begin the beginning of date of the booking
     * @param end the end date of the booking
     * @return true if beginning and ending dates are valid, do not exceed 7 days from one another, and the
     *         beginning date is within 3 months from today
     */
    private boolean checkDatesForBooking(Date begin, Date end){

        if(!begin.isValid()){ //1
            text_outputfield.appendText(begin.toString() + " - beginning date is not a valid calendar date.\n");
            return false;
        }
        if(compareToday(begin) <= BEFORE){ //1
            text_outputfield.appendText(begin.toString() + " - beginning date is not today or a future date.\n");
            return false;
        }
        if(isThreeMonthsFromToday(begin)){ //2
            text_outputfield.appendText(begin.toString() + " - beginning date beyond 3 months.\n");
            return false;
        }
        if(!end.isValid()){ //3
            text_outputfield.appendText(end.toString() + " - ending date is not a valid calendar date.\n");
            return false;
        }
        if(end.compareTo(begin) <= BEFORE){ //3
            text_outputfield.appendText(end.toString() + " - ending date must be equal or " +
                    "after the beginning date " + begin.toString() + "\n");
            return false;
        }
        if(isSevenDaysFromDate(begin, end)){ //4
            text_outputfield.appendText(begin.toString() + " ~ " + end.toString()
                    + " - duration more than a week.\n");
            return false;
        }

        return true;
    }

    /**
     * Helper method for booking a vehicle, determines if the beginning date of the booking to be made
     * has a conflict with any bookings in the list (i.e. the beginning date of the new booking is on the same
     * day or before any end booking that shares the same vehicle)
     *
     * @param plate the plate of the vehicle being checked in the bookings list
     * @param begin the beginning date to be booked
     * @param end the end date to be booked
     * @return false if there is a conflict, true otherwise
     */
    private boolean isBookingConflict(String plate, Date begin, Date end){
        for (int i = 0; i < reservation.size(); i++){
            Booking booking = reservation.get(i);
            Date bookingBegin = booking.getBegin();
            Date bookingEnd = booking.getEnd();

            //if we find a matching plate in the bookings list, check dates
            if (booking.getVehicle().getPlate().equals(plate)){
                if (begin.compareTo(bookingEnd) < AFTER && bookingBegin.compareTo(end) < AFTER){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks if there is a conflicting booking under an Employee's name by checking the beginning
     * dates of the booking to be made and any existing bookings under their name.
     *
     * @param employee the employee who is booking
     * @param begin the beginning date of what the employee wants to book
     * @param end the end date of what the employee wants to book
     * @return true if there is a conflict, false otherwise
     */
    private boolean isEmployeeConflict(Employee employee, Date begin, Date end){
        for (int i = 0; i < reservation.size(); i++){
            Booking booking = reservation.get(i);
            Date bookingBegin = booking.getBegin();
            Date bookingEnd = booking.getEnd();

            //if we find the employee in the bookings list, check dates
            if (booking.getEmployee().equals(employee)){
                if (begin.compareTo(bookingEnd) < AFTER && bookingBegin.compareTo(end) < AFTER){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks if a plate is properly formatted, ie if the first 5 characters of the plate are numbers.
     * @param plate the plate being checked
     * @return true if yes, false if no
     */
    private boolean isPlateHaveFiveNumbers(String plate){
        char plate0 = plate.charAt(0);
        char plate1 = plate.charAt(1);
        char plate2 = plate.charAt(2);
        char plate3 = plate.charAt(3);
        char plate4 = plate.charAt(4);

        return Character.isDigit(plate0) && Character.isDigit(plate1) && Character.isDigit(plate2) &&
                Character.isDigit(plate3) && Character.isDigit(plate4);
    }

    /**
     * Checks if the final character of a plate is valid, in that it is 'S', 'D', or 'X'
     * @param plate the plate being checked
     * @return true if yes, false if no
     */
    private boolean isFinalPlateLetterValid(String plate){
        Character plate5 = plate.charAt(5);
        return plate5.equals('S') || plate5.equals('D') || plate5.equals('X');
    }

    /**
     * Checks if the plate length is valid, the plate consists of 5 numbers and a letter, and if the final
     * character of the plate is 'S', 'D', or 'X'
     * @param plate the plate being checked
     * @return true if all checks are valid
     */
    private boolean checkPlateValidity(String plate){
        if (plate.length() != 6) {
            text_outputfield.appendText(plate + " - license plate number must be exactly 6 characters.\n");
            return false;
        }
        if (!isPlateHaveFiveNumbers(plate)) {
            text_outputfield.appendText(plate + " - first 5 characters must be numbers.\n");
            return false;
        }
        if (!isFinalPlateLetterValid(plate)) {
            text_outputfield.appendText(plate + " - last character is not a valid vehicle type.\n");
            return false;
        }

        return true;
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
     * Handles the actionevent for pressing import file in the vehicle reservation tab.
     * @param event on button press
     */
    @FXML
    public void importFile(ActionEvent event) throws FileNotFoundException {
        Stage stage = (Stage) b_loadfleetfromfile_reservation.getScene().getWindow();

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Open Text File for the Import");
        chooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Text Files", "*.txt"),
                new FileChooser.ExtensionFilter("All Files", "*.*"));

        File file = chooser.showOpenDialog(stage);
        if (file == null) {
            text_outputfield.appendText("Vehicles.txt not found.\n");
            return;
        }

        Scanner scanner = new Scanner(file);
        Vehicle[] loadedArray;

        try {
            loadedArray = fleet.load(scanner);
            int vehicleCount = 0;
            for(Vehicle v : loadedArray){
                if(v == null) break;
                vehicles.add(v.getPlate());
                vehicleCount++;
            }
            text_outputfield.appendText(vehicleCount + " vehicles loaded.\n");

        } catch (Exception e){
            text_outputfield.appendText("Error reading file: Ensure file is a vehicles.txt file.\n");
        }
    }

    /**
     *
     * handles deleting vehicles from fleet through GUI.
     * @param event when remove from fleet button is clicked, method is run
     */
    public void handleDeleteFromFleet(ActionEvent event){

        String plate = plateTextField.getText();

        if (plate.isEmpty()){
            text_outputfield.appendText("Missing data tokens for removing a vehicle.\n");
            return;
        }

        deleteFromFleet(plate);
    }

    /**
     * Deletes a vehicle from the fleet, given that the vehicle is already in the fleet
     * and is not part of the list of bookings (reservation).
     *
     * @param plate expects the format "command licenseplate"
     */
    public void deleteFromFleet(String plate) {

        Vehicle tempVehicle = getVehicleFromFleet(plate);

        if (tempVehicle == null){
            text_outputfield.appendText(plate + " is not in the fleet.\n");
            return;
        }

        //check if is in the bookings list, if is leave
        if(reservationHasVehicle(tempVehicle)){
            text_outputfield.appendText(plate + " - has existing bookings; cannot be removed.\n");
            return;
        }

        //check if vehicle is actually in the fleet before deleting
        if (!fleet.contains(tempVehicle)){
            text_outputfield.appendText(plate + " is not in the fleet.\n");
            return;
        }

        text_outputfield.appendText(plate + " has been removed from the fleet.\n");
        fleet.remove(tempVehicle);
        cb_pickvehiclefromfleet_return.getItems().remove(tempVehicle.getPlate());
    }

    /**
     * FX method for obtaining data from GUI for booking reservations
     * @param event when create booking button is clicked, method is run
     */
    @FXML
    private void handleBookVehicle(ActionEvent event){
        if (beginningDatePicker.getValue() == null
                || endingDatePicker.getValue() == null
                || cb_pickvehiclefromfleet_resevation.getValue() == null
                || campusChoiceBox.getValue() == null) {
            text_outputfield.appendText("Missing data tokens for creating a booking.\n");return;
        }

        // Get LocalDate object from the DatePicker
        LocalDate localDateBegin = beginningDatePicker.getValue();
        LocalDate localDateEnd = endingDatePicker.getValue();
        Date beginDate = new Date(localDateBegin.getMonthValue(),
                localDateBegin.getDayOfMonth(), localDateBegin.getYear());
        Date endDate = new Date(localDateEnd.getMonthValue(),
                localDateEnd.getDayOfMonth(), localDateEnd.getYear());

        String plate = cb_pickvehiclefromfleet_resevation.getValue();
        Campus campus = cb_pickcampus_reservation.getValue();
        Employee employee = employeeChoiceBox.getValue();

        bookVehicle(beginDate, endDate, plate, employee, campus);
    }

    /**
     *
     * Books a vehicle and adds that booking to the Booking list in Reservation
     * if the following criteria are checked:
     * 1. The beginning date should be a valid calendar date, be today or a future date.
     * 2. The beginning date should not be a date that is beyond 3 months from today.
     * 3. The ending date should be a valid calendar date, be the same as the beginning date,
     *    or a date after the beginning date.
     * 4. The duration from the beginning date to the ending date should not exceed 7 days.
     * 5. The license plate number does not exist in the fleet.
     * 6. The vehicle associated with the license plate number is not available for the dates entered.
     * 7. The employee is not eligible to book a vehicle.
     * 8. The employee has an existing booking conflicting with the dates entered.
     * 9. The campus is a valid location
     * 10. Correct number of tokens input
     *
     * @param begin beginning date object
     * @param end ending date object
     * @param plate vehicle plate
     * @param employee employee enum of booker
     * @param campus campus enum of vehicle location
     * expects format "command begindate enddate plate employee campus"
     */
    public void bookVehicle(Date begin, Date end, String plate, Employee employee, Campus campus) {

        if(campus == null){
            text_outputfield.appendText(campus + " - invalid location.\n"); return;
        }
        if (!checkDatesForBooking(begin, end)){
            return; //handles print statements in helper method
        }
        Vehicle tempVehicle = getVehicleFromFleet(plate);
        if (tempVehicle ==  null){
            text_outputfield.appendText(plate + " is not in the fleet.\n");
            return;
        }
        if (isBookingConflict(plate, begin, end)){
            text_outputfield.appendText(plate + " - booking with " + begin.toString() + " ~ "
                    + end.toString() + " not available.\n");
            return;
        }
        if (employee == null){
            text_outputfield.appendText(employee + " - not an eligible employee to book.\n");
            return;
        }
        if (isEmployeeConflict(employee, begin, end)){
            text_outputfield.appendText(employee + " - has an existing booking conflicting with booking date " +
                    begin + " ~ " + end + "\n");
            return;
        }

        Booking booking = new Booking(begin, end, employee, tempVehicle, campus);
        text_outputfield.appendText(booking.toString() + " booked.\n");
        reservation.add(booking);
    }

    /**
     * FX method for obtaining data from GUI for canceling reservations
     * @param event when cancel booking button is clicked, method is run
     */
    @FXML
    private void handleCancelBooking(ActionEvent event){

        if (beginningDatePicker.getValue() == null
                || endingDatePicker.getValue() == null
                || cb_pickvehiclefromfleet_resevation.getValue() == null) {
            text_outputfield.appendText("Missing data tokens for canceling a booking.\n");return;
        }

        // Get LocalDate object from the DatePicker
        LocalDate localDateBegin = beginningDatePicker.getValue();
        LocalDate localDateEnd = endingDatePicker.getValue();
        Date beginDate = new Date(localDateBegin.getMonthValue(),
                localDateBegin.getDayOfMonth(), localDateBegin.getYear());
        Date endDate = new Date(localDateEnd.getMonthValue(),
                localDateEnd.getDayOfMonth(), localDateEnd.getYear());

        String plate = cb_pickvehiclefromfleet_resevation.getValue();

        cancelBooking(beginDate, endDate, plate);
    }

    /**
     * Cancels an existing booking
     * @param begin beginning date object
     * @param end ending date object
     * @param plate vehicle plate
     */
    public void cancelBooking(Date begin, Date end, String plate) {

        Booking tempBooking = getBookingFromReservation(plate, begin, end);

        for(int i = 0; i < reservation.size(); i++){
            if(reservation.get(i).equals(tempBooking)){
                reservation.remove(tempBooking);
                text_outputfield.appendText(plate + ":" + begin.toString() + " ~ " + end.toString() +
                        " has been canceled.\n");
                return;
            }
        }

        text_outputfield.appendText(plate + ":" + begin + " ~ " + end + " - cannot find the booking.\n");
    }

    /**
     * Handles the actionevent for pressing complete trip in the vehicle returns tab
     * @param event on button press
     */
    @FXML
    public void handleReturnVehicle(ActionEvent event) {
        if(dp_pickendingdate_return.getValue() == null
                || cb_pickvehiclefromfleet_return.getValue() == null
                || tf_writenewmileage_return.getText() == null)
        {text_outputfield.appendText("Missing data tokens for returning a vehicle.\n"); return;}

        LocalDate localDate = dp_pickendingdate_return.getValue();
        Date date = new Date(localDate.getMonthValue(),  localDate.getDayOfMonth(), localDate.getYear());
        String plate = cb_pickvehiclefromfleet_return.getValue();
        int endMileage;

        try {
            endMileage = Integer.parseInt(tf_writenewmileage_return.getText());
        } catch (NumberFormatException e){
            text_outputfield.appendText("Input an integer for mileage.\n"); return;
        }

        returnVehicle(date, plate, endMileage); //removes booking from reservations list
        vehicles.remove(plate); //remove plate from combobox options
    }

    /**
     * Returns a vehicle when a trip is completed if it meets the following criteria:
     * 1. The booking associated with the ending date and vehicle exists in the list of bookings.
     * 2. The ending date should be the earliest ending date in the list of bookings.
     * 3. The new mileage should not be 0 or negative; it should be positive and greater than the
     *    original mileage when it was booked.
     *
     * @param end the end date of the booking
     * @param plate the plate of the vehicle in the booking
     * @param endMileage the final mileage to be reported
     */
    public void returnVehicle(Date end, String plate, int endMileage) {
        Booking tempBooking = getBookingFromReservation(plate, null, end);

        if (tempBooking == null){
            text_outputfield.appendText(plate + " booked with ending date " + end.toString() + " - cannot find the booking.\n");
            return;
        }
        Date earliestEndDate = findEarliestEndDate();
        if (!end.equals(earliestEndDate)){
            text_outputfield.appendText(plate + " booked with end date "
                    + end.toString() + " - returning not in order of ending date.\n");
            return;
        }
        Vehicle tempVehicle = tempBooking.getVehicle();
        if (!isValidMileage(endMileage)){
            text_outputfield.appendText(endMileage + " - invalid mileage.\n");
            return;
        }
        if (endMileage <= tempVehicle.getMileage()){
            text_outputfield.appendText("Invalid mileage - current mileage: " + tempVehicle.getMileage()
                    + " entered mileage: " + endMileage + "\n");
            return;
        }

        Campus pickupCampus = tempVehicle.getCampus();
        Campus dropOffCampus = tempBooking.getDropOff();
        reservation.remove(tempBooking); //remove the booking from the bookings list
        Trip newTrip = null;
        if(pickupCampus.equals(dropOffCampus)){
            newTrip = new Trip(tempBooking, tempVehicle.getMileage(), endMileage, false);
        } else {
            newTrip = new Trip(tempBooking, tempVehicle.getMileage(), endMileage, true);
        }
        tripList.add(newTrip);
        text_outputfield.appendText("Trip completed: " + newTrip + " [picked up: " + newTrip.getBooking().getVehicle().getCampus() + "]\n");
        tempVehicle.setMileage(endMileage); //update that vehicles current mileage to its ending mileage
        tempVehicle.setCampus(dropOffCampus); //update the vehicles current location to its dropoff location
    }

    /**
     * Handles the actionevent for pressing print fleet in the vehicle reporting tab
     * @param event on button press
     */
    @FXML
    public void setB_printfleet(ActionEvent event){
        printF();
    }

    /**
     * Prints list of vehicles ordered by campus, make, then date obtained
     */
    public void printF(){
        if(fleet.isEmpty()){
            text_outputfield.appendText("There is no vehicle in the fleet.\n");
            return;
        }
        text_outputfield.appendText("*List of vehicles in the fleet, ordered by location/make/date obtained.\n");
        String[] fleetArray = fleet.print(fleet);
        for (String s : fleetArray) {
            if(s == null) break;
            text_outputfield.appendText(s + "\n");
        }
        text_outputfield.appendText("*end of list.\n");
    }


    /**
     * Handles the actionevent for the reservation printing combobox
     * @param event on combobox select
     */
    @FXML
    public void handleReservationPrint(ActionEvent event){
        String printCommand = cb_printreservations.getValue();
        switch (printCommand){
            case "by department/employee (PD)": printD(); break;
            case "by location/plate/beginning date (PR)": printR(); break;
        }
    }

    /**
     * Prints list of bookings ordered by license plate, then beginning date
     */
    public void printR(){
        if (reservation.isEmpty()){
            text_outputfield.appendText("There is no booking record.\n");
            return;
        }

        text_outputfield.appendText("*List of reservations ordered by location/license " +
                "plate/beginning date.\n");
        String[] bookingArray = reservation.printByCampus(reservation);
        for (String s : bookingArray){
            if(s == null) break;
            text_outputfield.appendText(s + "\n");
        }
        text_outputfield.appendText("*end of list.\n");
    }

    /**
     * Prints list of bookings by department, then by employee
     */
    public void printD(){
        if (reservation.isEmpty()){
            text_outputfield.appendText("There is no booking record.\n");
            return;
        }
        text_outputfield.appendText("*List of reservations ordered by department and employee.\n");
        String[] bookingArray = reservation.printByDept(reservation);
        for (String s : bookingArray){
            if(s == null) break;
            text_outputfield.appendText(s + "\n");
        }
        text_outputfield.appendText("*end of list.\n");
    }


    /**
     * Handles the actionevent for the triplist printing combobox
     * @param event on combobox select
     */
    @FXML
    public void handleTripListPrint(ActionEvent event){
        String printCommand = cb_printcompletedtrips.getValue();
        switch (printCommand){
            case "by plate/ending date (PT)": printT(); break;
            case "cost report by department (PC)": printC(); break;
        }
    }

    /**
     * Prints the trip list in order of ending date (oldest to newest)
     */
    public void printT(){
        if(tripList.isEmpty()){
            text_outputfield.appendText("There is no completed trips.\n");
            return;
        }

        text_outputfield.appendText("*List of completed trips ordered by license plate and ending date.\n");
        String[] tripArray = tripList.print(tripList);
        for(String s : tripArray){
            if(s == null) break;
            text_outputfield.appendText(s + "\n");
        }
        text_outputfield.appendText("*end of list.\n");
    }

    /**
     * Prints the trip list and the related charges and possible surcharges of each completed trip
     * per department, and sums the total for each department.
     */
    public void printC(){
        if(tripList.isEmpty()){
            text_outputfield.appendText("There is no archived trips for the cost report.\n");
            return;
        }
        text_outputfield.appendText("*List of charges ordered by department.\n");
        String[] tripArray = tripList.printCharges(tripList);
        for(String s : tripArray){
            if(s == null) break;
            text_outputfield.appendText(s + "\n");
        }
        text_outputfield.appendText("*end of list.\n");
    }

    /**
     * handles selecting vehicle make radio button
     */
    @FXML
    private Make getMakeButton(){

        // store the selected toggle
        Toggle selectedToggle = makeGroup.getSelectedToggle();

        // check whether button was selected
        if (selectedToggle == null) {
            return null;
        }

        // safe to cast now
        RadioButton selected = (RadioButton) selectedToggle;

        return switch (selected.getText()) {
            case "FORD" -> Make.FORD;
            case "CHEVY" -> Make.CHEVY;
            case "TOYOTA" -> Make.TOYOTA;
            case "HONDA" -> Make.HONDA;
            default -> null;
        };
    }

    /**
     * FX method for obtaining data from GUI
     * @param event when add to fleet button is clicked, method is run
     */
    @FXML
    private void handleAddToFleet(ActionEvent event){
        if (plateTextField.getText() == null || obtainDatePicker.getValue() == null|| getMakeButton() == null
                || campusChoiceBox.getValue() == null || mileageTextField.getText().isEmpty()) {
            text_outputfield.appendText("Missing data tokens for adding a vehicle.\n");return;
        }

        // Get LocalDate object from the DatePicker
        LocalDate localDate = obtainDatePicker.getValue();
        Date date = new Date(localDate.getMonthValue(),  localDate.getDayOfMonth(), localDate.getYear());
        String plate = plateTextField.getText();
        Make make = getMakeButton();
        Campus campus = campusChoiceBox.getValue();
        int mileage = Integer.parseInt(mileageTextField.getText());

        addToFleet(plate, date, make, mileage, campus);
    }

    /**
     *  Adds a vehicle to the fleet if the following conditions are met;
     *  1. There are 6 tokens input and the license plate is 5 numbers then S, D, or X
     *  2. The date obtained should be a valid calendar date.
     *  3. The date obtained should not be today or a future date.
     *  4. The make should be one of the four makes that the system manages.
     *  5. The mileage should not be 0 or negative.
     *  6. The vehicle being added should not be in the fleet already.
     *  7. The campus is a valid location.
     * @param plate vehicle plate
     * @param dateObtained obtained date object
     * @param make make enum of vehicle
     * @param mileage int mileage of vehicle
     * @param campus campus enum of vehicle location
     */
    public void addToFleet(String plate, Date dateObtained, Make make, int mileage, Campus campus) {

        if(!checkPlateValidity(plate)){
            return;
        }
        if (!dateObtained.isValid()) { //1
            text_outputfield.appendText(dateObtained.toString() + " - invalid calendar date."); return;
        }
        if (compareToday(dateObtained) >= 0) { //2
            text_outputfield.appendText(dateObtained.toString() + " - is today or a future date."); return;
        }
        if (make == null) { //3
            text_outputfield.appendText(make + " - invalid make."); return;
        }
        if (mileage <= 0) { //4
            text_outputfield.appendText(mileage + " - invalid mileage."); return;
        }
        if (campus == null) {
            text_outputfield.appendText(campus + " - invalid location."); return;
        }

        Vehicle vehicle = createVehicle(plate, dateObtained, make, mileage, campus);
        if (fleet.contains(vehicle)) { //5
            text_outputfield.appendText(vehicle.toString() + " is already in the fleet."); return;
        }

        fleet.add(vehicle);
        vehicles.add(vehicle.getPlate());
        text_outputfield.appendText(vehicle.toString() + " has been added to the fleet.\n");
    }
}