package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.Date;

/**
 * Extended from the vehicle class, this class defines a Truck vehicle object
 * and how to calculate its relevant charges and surcharges.
 *
 * @author Elliot Silva
 */
public class Truck extends Vehicle{
    private double CHARGE_PER_MILE = 2.99;
    private double SURCHARGE_FLAT = 39.99;

    /**
     * Constructor for a truck vehicle, which calls the superclass Vehicle constructor
     * @param plate the plate of the truck, which must end in 'S'
     * @param obtained the day the truck was obtained
     * @param make the make of the truck
     * @param mileage the current mileage of the truck
     * @param campus the current location of the truck
     */ 
    public Truck (String plate, Date obtained, Make make, int mileage, Campus campus){
        super(plate, obtained, make, mileage, campus);
    }

    /**
     * Calculates the cost of a trip based off of the truck rates
     * @param mileageUsed the mileage driven
     * @return the total charge
     */
    public double charge(int mileageUsed){
        return CHARGE_PER_MILE * mileageUsed;
    }

    /**
     * Calculates the cost of the surcharge of a trip, which there only is if the trips dropOff location
     * is different from the vehicles originating campus.
     *
     * @param mileageUsed the mileage driven
     * @param surcharge true if there is a surcharge, false if not
     * @return the total surcharge
     */
    public double surcharge(int mileageUsed, boolean surcharge){
        if(surcharge){
            return SURCHARGE_FLAT;
        }
        return 0;
    }

    /**
     * The string representation of a truck object.
     * @return returns string detailing the vehicle's data, in the format
     *         "plate:[make:truck] dateObtained [mileage] [campus]"
     */
    @Override
    public String toString() {
        return super.plate + "[" + super.make + ":truck] " + super.obtained.toString()
                + " [mileage:" + super.mileage + "] [" + super.campus + ":" + super.campus.getCity() + "]";
    }
}
