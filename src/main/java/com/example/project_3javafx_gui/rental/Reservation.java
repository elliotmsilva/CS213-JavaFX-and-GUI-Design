package com.example.project_3javafx_gui.rental;

import com.example.project_3javafx_gui.util.List;
import com.example.project_3javafx_gui.util.Sort;

/**
 * Class defining a Reservation object.
 * Extends List<Booking>, creating a booking list that holds a
 * list of bookings.
 *
 * @author Sebastian Clarke
 */
public class Reservation extends List<Booking> {
    private final int MAX_BOOKING_SIZE = 5000;

    /**
     * Default reservation constructor, initialize the generic list
     */
    public Reservation(){
        super();
    }

    /**
     * prints bookings ordered by the city location of the campus,
     * then by license plate, then by beginning dates.
     * @param reservation the target list to print
     */
    public String[] printByCampus(Reservation reservation){
        String[] bookingArray = new String[MAX_BOOKING_SIZE];

        Sort.printReservationByCampusSort(reservation);
        int i = 0;
        for (Booking b : reservation) {
            bookingArray[i] = b.toString();
            i++;
        }

        return bookingArray;
    }

    /**
     * prints bookings ordered by department
     * @param reservation the target reservation list to print
     */
    public String[] printByDept(Reservation reservation){
        String[] bookingArray = new String[MAX_BOOKING_SIZE];
        int index = 0;

        //call department sort
        Sort.sortReservationByDepartment(reservation);

        //print department flags that ensure header prints once per department
        int PRINT_BAIT = 1, PRINT_CS = 1, PRINT_EE = 1, PRINT_ITI = 1, PRINT_MATH = 1;

        for (int i = 0; i < reservation.size(); i++){
            //print department header the first time it shows up
            switch(reservation.get(i).getEmployee().getDept()){
                case BAIT: if(PRINT_BAIT == 1){
                    bookingArray[index++] = ("--Business Analytics and Information Technology--");
                    PRINT_BAIT--;
                }
                    break;
                case CS: if(PRINT_CS == 1){
                    bookingArray[index++] = ("--Computer Science--");
                    PRINT_CS--;
                }
                    break;
                case EE: if(PRINT_EE == 1){
                    bookingArray[index++] = ("--Electrical Engineering--");
                    PRINT_EE--;
                }
                    break;
                case ITI: if(PRINT_ITI == 1){
                    bookingArray[index++] = ("--Information Technology and Informatics--");
                    PRINT_ITI--;
                }
                    break;
                case MATH: if(PRINT_MATH == 1){
                    bookingArray[index++] = ("--Mathematics--");
                    PRINT_MATH--;
                }
                    break;
            }

            //print that reservation
            bookingArray[index++] = reservation.get(i).toString();
            }

        return bookingArray;
        }
    }