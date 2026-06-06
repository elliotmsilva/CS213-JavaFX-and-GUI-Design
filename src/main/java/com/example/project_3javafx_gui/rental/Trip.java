package com.example.project_3javafx_gui.rental;

/**
 * Class defining a Trip object, which contains a trip's beginning and
 * ending mileage as integers, as well as a Booking object which contains
 * the trip's booking information.
 *
 * @author Elliot Silva
 */
public class Trip {
    private Booking booking;
    private int beginMileage;
    private int endMileage;
    private boolean surcharge;

    /**
     * Constructor method for making a Trip object
     * @param booking the booking object for the trip, includes vehicle and others
     * @param beginMileage the original mileage for the trip
     * @param endMileage the ending mileage for the trip
     * @param surcharge whether there is a surcharge
     */
    public Trip(Booking booking, int beginMileage, int endMileage, boolean surcharge) {
        this.booking = booking;
        this.beginMileage = beginMileage;
        this.endMileage = endMileage;
        this.surcharge = surcharge;
    }

    /**
     * Returns the Booking object of a trip
     * @return the booking
     */
    public Booking getBooking() {
        return booking;
    }

    /**
     * Sets the Booking object of a trip
     * @param booking the booking to be set
     */
    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    /**
     * Returns the beginning mileage of a trip
     * @return the beginning mileage as an integer
     */
    public int getBeginMileage() {
        return beginMileage;
    }

    /**
     * Sets the beginning mileage for a trip
     * @param beginMileage the mileage being set
     */
    public void setBeginMileage(int beginMileage) {
        this.beginMileage = beginMileage;
    }

    /**
     * Returns the ending mileage for a trip
     * @return the ending mileage as an integer
     */
    public int getEndMileage() {
        return endMileage;
    }

    /**
     * Sets the ending mileage for a trip
     * @param endMileage the mileage being set
     */
    public void setEndMileage(int endMileage) {
        this.endMileage = endMileage;
    }

    /**
     * Checks if there is a surcharge
     * @return true if yes, false if no
     */
    public boolean isSurcharge() {
        return surcharge;
    }

    /**
     * Set the surcharge value, true if there is, false if not
     * @param surcharge the boolean
     */
    public void setSurcharge(boolean surcharge) {
        this.surcharge = surcharge;
    }

    /**
     * Returns the string representation of a trip object in the format:
     * licenseplate begindate ~ enddate originalmilage currentmileage mileageused [dropoffcampus] [pickedupcampus]
     *
     * If there is a surcharge, it will be denoted by "**" in the drop-off field.
     *
     * @return the string representation of a trip
     */
    @Override
    public String toString() {
        if (this.isSurcharge()) {
            return this.booking.getVehicle().getPlate() + " "
                    + this.booking.getBegin().toString() + " ~ " + this.booking.getEnd().toString()
                    + " mileage(old): " + this.beginMileage
                    + " mileage(new): " + this.endMileage
                    + " mileage(used): " + (this.endMileage - this.beginMileage)
                    + " [dropped off: " + this.booking.getDropOff() + "**]";
        }

        return this.booking.getVehicle().getPlate() + " "
                + this.booking.getBegin().toString() + " ~ " + this.booking.getEnd().toString()
                + " mileage(old): " + this.beginMileage
                + " mileage(new): " + this.endMileage
                + " mileage(used): " + (this.endMileage - this.beginMileage)
                + " [dropped off: " + this.booking.getDropOff() + "]";
    }

    /**
     * Compares the booking details of two trips (beginning date, end date,
     * the employee of the trip, and the license plate (from the vehicle class)).
     *
     * @param obj the reference object with which to compare.
     * @return true if the booking details are the same, false otherwise
     */
    @Override
    public boolean equals(Object obj){
        if (obj instanceof Trip){
            Booking booking = ((Trip) obj).getBooking();

            return this.booking.equals(booking);
        }
        return false;
    }

}
