package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.Date;

/**
 * Extended from the vehicle class, this class defines a Utility vehicle object
 * and how to calculate its relevant charges and surcharges.
 *
 * @author Elliot Silva
 */
public class Utility extends Vehicle {
    private double CHARGE_PER_MILE = 1.99;
    private double SURCHARGE_RATE = 0.30;
    private double SURCHARGE_MAX = 35.99;

    /**
     * Constructor for a utility vehicle, which calls the superclass Vehicle constructor
     * @param plate the plate of the utility, which must end in 'S'
     * @param obtained the day the utility was obtained
     * @param make the make of the utility
     * @param mileage the current mileage of the utility
     * @param campus the current location of the utility
     */
    public Utility (String plate, Date obtained, Make make, int mileage, Campus campus){
        super(plate, obtained, make, mileage, campus);
    }

    /**
     * Calculates the cost of a trip based off of the utility rates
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
            double totalCharge = mileageUsed * SURCHARGE_RATE;

            if(totalCharge > SURCHARGE_MAX){
                totalCharge = SURCHARGE_MAX;
            }

            return totalCharge;
        }

        return 0;
    }

    /**
     * The string representation of a utility object.
     * @return returns string detailing the vehicle's data, in the format
     *         "plate:[make:utility] dateObtained [mileage] [campus]"
     */
    @Override
    public String toString() {
        return super.plate + "[" + super.make + ":utility] " + super.obtained.toString()
                + " [mileage:" + super.mileage + "] [" + super.campus + ":" + super.campus.getCity() + "]";
    }
}
