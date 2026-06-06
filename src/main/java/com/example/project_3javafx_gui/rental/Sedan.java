package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.Date;

/**
 * Extended from the vehicle class, this class defines a Sedan vehicle object
 * and how to calculate its relevant charges and surcharges.
 *
 * @author Elliot Silva
 */
public class Sedan extends Vehicle{
    private double CHARGE_PER_MILE = 1.79;
    private double SURCHARGE_RATE = 0.25;
    private double SURCHARGE_MAX = 32.99;

    /**
     * Constructor for a sedan vehicle, which calls the superclass Vehicle constructor
     * @param plate the plate of the sedan, which must end in 'S'
     * @param obtained the day the sedan was obtained
     * @param make the make of the sedan
     * @param mileage the current mileage of the sedan
     * @param campus the current location of the sedan
     */
    public Sedan (String plate, Date obtained, Make make, int mileage, Campus campus){
        super(plate, obtained, make, mileage, campus);
    }

    /**
     * Calculates the cost of a trip based off the sedan charge rates.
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
     * @return the total surcharge, if there is one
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
     * The string representation of a sedan object.
     * @return returns string detailing the vehicle's data, in the format
     *         "plate:[make:sedan] dateObtained [mileage] [campus]"
     */
    @Override
    public String toString() {
        return super.plate + "[" + super.make + ":sedan] " + super.obtained.toString()
                + " [mileage:" + super.mileage + "] [" + super.campus + ":" + super.campus.getCity() + "]";
    }
}
