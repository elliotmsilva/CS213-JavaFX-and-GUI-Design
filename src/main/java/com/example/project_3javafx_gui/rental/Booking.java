package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.Date;

/**
 * Class defining a Booking object, which contains two date objects where one contains
 * information on the beginning date of the booking and the ending date of the booking,
 * an employee enum that contains the name of the employee who booked the vehicle, a vehicle
 * object that contains the requested vehicle for the booking, and a campus defining the drop-off
 * location of the vehicle.
 *
 * @author Sebastian Clarke and Elliot Silva
 */
public class Booking {
    private Date begin;
    private Date end;
    private Employee employee;
    private Vehicle vehicle;
    private Campus dropOff;

    /**
     * default Booking constructor
     */
    public Booking(){}

    /**
     * Constructor to create a Booking object
     * @param begin beginning date of booking
     * @param end end date of booking
     * @param employee employee enum of booker
     * @param vehicle Vehicle object of booked vehicle
     * @param dropOff the campus the vehicle was dropped off at
     */
    public Booking(Date begin, Date end, Employee employee, Vehicle vehicle, Campus dropOff) {
        this.begin = begin;
        this.end = end;
        this.employee = employee;
        this.vehicle = vehicle;
        this.dropOff = dropOff;
    }

    /**
     * Checks if two booking objects are equal, dependent on their vehicle, dates, and drop-off location
     * @param obj the reference to the object to be compared
     * @return return true if two booking objects have the same vehicle,
     * beginning and ending dates, and drop-off location are the same; return false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
          if (obj instanceof Booking booking) {
              //call the equals() in String.
              return this.vehicle.getPlate().equals(booking.vehicle.getPlate())
                      && this.getBegin().equals(booking.getBegin())
                      && this.getEnd().equals(booking.getEnd())
                      && this.getDropOff().equals(booking.getDropOff());
          }
        return false;
    }

    /**
     * Return a textual representation of the Vehicle object.
     * @return a string detailing the vehicle's data, in the format:
     * plate:make [vehiclecampus:city] begindate ~ enddate [dropoffcampus] [employee]
     */
    @Override
    public String toString() {
        return this.vehicle.getPlate() + ":" + this.vehicle.getMake()
                + " [" + this.vehicle.getCampus() + ":" + this.vehicle.getCampus().getCity() + "] "
                + this.getBegin().toString() + " ~ " + this.getEnd().toString()
                + " [drop off:" + this.getDropOff() + "] ["
                + this.getEmployee() + "]";

    }

    /**
     * Gets the beginning date of booking
     * @return returns a date object of begin date
     */
    public Date getBegin() { return begin; }

    /**
     * set the beginning date of booking
     * @param begin date object of begin date
     */
    public void setBegin(Date begin) {
        this.begin = begin;
    }

    /**
     * Gets the end date of booking
     * @return returns a date object of end date
     */
    public Date getEnd() {
        return end;
    }

    /**
     * set the end date of booking
     * @param end date object of ending date
     */
    public void setEnd(Date end) {
        this.end = end;
    }

    /**
     * Gets the employee that made the booking
     * @return returns a employee enum of employee name
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * set the booker employee enum
     * @param employee employee name enum of booker
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    /**
     * Gets the booked vehicle
     * @return returns a Vehicle object of booked vehicle
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * set the booked vehicle
     * @param vehicle vehicle object
     */
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /**
     * Gets the drop off location of a booking
     * @return the drop off location
     */
    public Campus getDropOff() {
        return dropOff;
    }

    /**
     * Sets the drop-off campus of a booking
     * @param dropOff the campus being set
     */
    public void setDropOff(Campus dropOff) {
        this.dropOff = dropOff;
    }

}
