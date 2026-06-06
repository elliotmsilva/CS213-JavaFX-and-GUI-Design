package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.Date;

/**
 * An abstract class representing a Vehicle object, which can either be a Sedan, Utility, or Truck.
 * This parent class defines the methods available to the vehicle subclasses.
 *
 * @author Elliot Silva
 */
public abstract class Vehicle implements Comparable<Vehicle> {
    protected String plate;
    protected Date obtained;
    protected Make make;
    protected Campus campus;
    protected int mileage;

    /**
     * Default Vehicle constructor
     */
    public Vehicle(){
    }

    /**
     * constructor to form a Vehicle object
     * @param plate string of the license plate of the vehicle
     * @param obtained the date object containing the vehicle's obtained date
     * @param make make enum of the vehicle's make
     * @param mileage integer representing vehicle's mileage amount
     * @param campus campus enum where the vehicle is being booked from
     */
    public Vehicle(String plate, Date obtained, Make make, int mileage, Campus campus) {
        this.plate = plate;
        this.obtained = obtained;
        this.make = make;
        this.mileage = mileage;
        this.campus = campus;
    }

    /**
     * Abstract method for determining the charge accosted for renting a vehicle
     * @param mileageUsed the mileage driven
     * @return the charge price as a double
     */
    public abstract double charge(int mileageUsed);

    /**
     * Abstract method for determining the surcharge accosted for renting a vehicle,
     * if it was returned on a different campus than it originated.
     * @param mileageUsed the mileage driven
     * @param surcharge true if there is a surcharge, false if not
     * @return the surcharge price as a double
     */
    public abstract double surcharge(int mileageUsed, boolean surcharge);

    /**
     * Abstract method for returning the string representation of a vehicle object,
     * dependent on the vehicle type (sedan, utility, or truck).
     * @return returns string detailing the vehicle's data, in the format
     *         "plate:[make:vehicletype] dateObtained [mileage] [campus]"
     */
    @Override
    public abstract String toString();

    /**
     * Checks if two vehicles are equal, by comparing their plates.
     * Because the type of vehicle (sedan, utility, truck) are determined by the final letter
     * of their plate, Vehicle defines this method.
     *
     * @param obj the reference object with which to compare.
     * @return returns true if two vehicles have the same license plate;
     * returns false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Vehicle vehicle){
            return this.plate.equals(vehicle.plate);
        }
        return false;
    }

    /**
     * Compares two vehicle objects by their license plates, alphanumerically. Because
     * the 3 vehicle types are determined by their final plate character, this method remains.
     * @param vehicle the vehicle object to be compared.
     * @return return 1 if this vehicle object is greater than "vehicle", return -1 if smaller;
     *         return 0 if they are equal.
     **/
    @Override
    public int compareTo(Vehicle vehicle) { //a.compareTo(b) is called.
        //this is "a", event is "b"
        int compare = this.plate.compareTo(vehicle.plate);
        if (compare < 0) return -1;
        if (compare > 0) return 1;
        return 0;
    }

    /**
     * Gets the plate of vehicle
     * @return returns a string of the vehicle plate
     */
    public String getPlate() {
        return plate;
    }

    /**
     * Sets the plate of vehicle
     * @param plate the license plate of vehicle as a string
     */
    public void setPlate(String plate) {
        this.plate = plate;
    }

    /**
     * Gets the obtained date of vehicle
     * @return returns date object containing vehicle obtained date
     */
    public Date getObtained() {
        return obtained;
    }

    /**
     * Sets obtained date of vehicle
     * @param obtained date object containing vehicle obtained date
     */
    public void setObtained(Date obtained) {
        this.obtained = obtained;
    }

    /**
     * Gets the make enum of vehicle
     * @return returns make enum of vehicle
     */
    public Make getMake() {return make;}

    /**
     * Sets make of vehicle
     * @param make make enum value
     */
    public void setMake(Make make) {
        this.make = make;
    }

    /**
     * Gets the mileage of vehicle
     * @return returns mileage of vehicle as integer
     */
    public int getMileage() {
        return mileage;
    }

    /**
     * Sets mileage of vehicle
     * @param mileage integer value of vehicle's mileage
     */
    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    /**
     * Gets the campus enum of a vehicle
     * @return the campus enum object
     */
    public Campus getCampus() {
        return campus;
    }

    /**
     * Sets the campus of a vehicle
     * @param campus the campus being set
     */
    public void setCampus(Campus campus) {
        this.campus = campus;
    }
}