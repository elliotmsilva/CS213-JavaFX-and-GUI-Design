package com.example.project_3javafx_gui.util;

/**
 * Class creating a date object which contains the month, day, and year.
 * @author Elliot Silva (es1242)
 */
public class Date implements Comparable<Date>{
    //Numbers used in the compareTo function
    private static final int BEFORE = -1;
    private static final int AFTER = 1;
    private static final int SAME = 0;

    //Months in the calendar
    private static final int JANUARY = 1;
    private static final int FEBRUARY = 2;
    private static final int MARCH = 3;
    private static final int APRIL = 4;
    private static final int MAY = 5;
    private static final int JUNE = 6;
    private static final int JULY = 7;
    private static final int AUGUST = 8;
    private static final int SEPTEMBER = 9;
    private static final int OCTOBER = 10;
    private static final int NOVEMBER = 11;
    private static final int DECEMBER = 12;

    //Numbers defining the maximums and minimums of years, months, and days
    private static final int MAX_YEAR = 2100;
    private static final int MIN_YEAR = 1900;

    private static final int MAX_MONTH = 12;
    private static final int MIN_MONTH = 1;

    private static final int DAYS_JAN_MAR_MAY_JUL_AUG_OCT_DEC = 31;
    private static final int DAYS_APR_JUN_SEP_NOV = 30;
    private static final int DAYS_FEB_LEAP = 29;
    private static final int DAYS_FEB_NONLEAP = 28;
    private static final int MIN_DAY = 1;

    //Numbers needed to determine leap year
    private static final int QUADRENNIAL = 4;
    private static final int CENTENNIAL = 100;
    private static final int QUARTERCENTENNIAL = 400;

    //instance variables
    private int month;
    private int day;
    private int year;

    /**
     * General constructor to form a date object, in mm/dd/yyyy
     * @param month The month of the year, from 1 (Jan) to 12 (Dec)
     * @param day The day of the month
     * @param year The year of the date
     */
    public Date(int month, int day, int year){
        this.month = month;
        this.day = day;
        this.year = year;
    }

    /**
     * Method to check if the month provided is acceptable (1-12)
     * @param date The date being checked
     * @return returns true if month is valid, false otherwise
     */
    private boolean checkMonth(Date date){
        if (date.getMonth() > MAX_MONTH || date.getMonth() < MIN_MONTH){
            return false;
        }
        return true;
    }

    /**
     * Method to check if the day provided is acceptable, depending on the month and if it is a leap year
     * @param date the date being checked
     * @return returns true if the day is valid, false otherwise
     */
    private boolean checkDay(Date date){
        int month = date.getMonth();
        int day = date.getDay();

        if (month == FEBRUARY){
            if(isLeap(date)){
                return (day <= DAYS_FEB_LEAP && day >= MIN_DAY);
            }
            else {
                return (day <= DAYS_FEB_NONLEAP && day >= MIN_DAY);
            }
        }
        else if (month == APRIL || month == JUNE || month == SEPTEMBER || month == NOVEMBER){
            return (day <= DAYS_APR_JUN_SEP_NOV && day >= MIN_DAY);
        }
        else {
            return (day <= DAYS_JAN_MAR_MAY_JUL_AUG_OCT_DEC && day >= MIN_DAY);
        }
    }

    /**
     * Method to check whether a year is a leap year or not
     * @param date The date being checked
     * @return returns true if it is a leap year, false otherwise
     */
    private boolean isLeap(Date date){
        int year = date.getYear();
        if (year % QUADRENNIAL == 0){
            if(year % CENTENNIAL == 0) {
                if(year % QUARTERCENTENNIAL == 0){
                    return true;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the month from a date
     * @return the month as an integer
     */
    public int getMonth() {
        return month;
    }

    /**
     * Sets the month in a date
     * @param month the integer being put into the Date's month field
     */
    public void setMonth(int month) {
        this.month = month;
    }

    /**
     * Gets the day from a date
     * @return the day as an integer
     */
    public int getDay() {
        return day;
    }

    /**
     * Sets the day in a date
     * @param day the integer being put into the Date's day field
     */
    public void setDay(int day) {
        this.day = day;
    }

    /**
     * Gets the year from a date
     * @return the year as an integer
     */
    public int getYear() {
        return year;
    }

    /**
     * Sets the year in a date
     * @param year the integer being put into the Date's year field
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Returns the date as a string of "mm/dd/yyyy"
      * @return the date as a string
     */
    @Override
    public String toString(){
        return this.month + "/" + this.day + "/" + this.year;
    }

    /**
     * Compares a date with an object: If the object is a date, checks they have the same day, month, and year.
     * @param obj the reference object with which to compare
     * @return true if the dates are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj){
        if (obj instanceof Date) { //if object is a date object
            Date date = (Date) obj; //cast into date object
            return (date.getDay()==this.day && date.getMonth()==this.month && date.getYear()==this.year);
        }
        return false;
    }

    /**
     * Compares two dates by their year, month, then day
     * @param date the date being compared against
     * @return returns BEFORE (-1) if the date is older than the parameter date
     *         returns AFTER (1) if the date comes after than the parameter date
     *         returns SAME (0) if they are the same date
     */
    @Override
    public int compareTo(Date date){
        if (this.year < date.getYear()){
            return BEFORE;
        }
        else if (this.year > date.getYear()){
            return AFTER;
        }
        else if (this.year == date.getYear()){

            if (this.month < date.getMonth()){
                return BEFORE;
            }
            else if (this.month > date.getMonth()){
                return AFTER;
            }
            else if (this.month == date.getMonth()){

                if (this.day < date.getDay()){
                    return BEFORE;
                }
                else if (this.day > date.getDay()){
                    return AFTER;
                }
            }
        }
        return SAME;
    }

    /**
     * Checks if a date is valid
     * @return true if the date is valid, false otherwise
     */
    public boolean isValid(){
        int month = this.getMonth();
        int day = this.getDay();
        int year = this.getYear();
        Date date = new Date (month, day, year);

        if (!checkMonth(date)){
            return false;
        }
        if (!checkDay(date)){
            return false;
        }
        if (date.getYear() < MIN_YEAR || date.getYear() > MAX_YEAR){
            return false;
        }
        return true;
    }
}
