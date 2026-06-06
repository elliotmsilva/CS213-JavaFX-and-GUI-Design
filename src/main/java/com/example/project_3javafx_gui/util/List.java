package com.example.project_3javafx_gui.util;

import com.example.project_3javafx_gui.rental.*;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * generic list class for collection classes: Fleet, Reservation, and TripList.
 * Contains a constant integer CAPACITY with value 4
 * that initializes the vehicle array with a default size of 4,
 * a general object array, and a private integer size for the
 * size of the array
 *
 * @author Sebastian Clarke (sbc117)
 */
public class List<E> implements Iterable<E>{
    private static final int CAPACITY = 4; //initial capacity
    private E[] objects; //E is the name for the generic type
    private int size;

    /**
     * private inner class for the iterator to work properly
     */
    private class ListIterator<E> implements Iterator<E> {

        //current index when traversing the list (array)
        int currentIndex = 0;

        /**
         * if it’s empty or at the end of the array
         * check if size is 0 or current reaches the end of array
         * @return true if currentIndex < size
         */
        @Override
        public boolean hasNext(){

            return currentIndex < size;
        }

        /**
         * return the next object in the list
         * return the object indexed by current and increment current by 1
         * @return next object in list
         */
        @Override
        public E next(){

            if (!hasNext()){
                //throws NoSuchElementException if no next element
                throw new NoSuchElementException();
            }

            return (E) objects[currentIndex++];
        }
    }

    /**
     * search for the given object
     * @param e target object to search for
     * @return returns index of object if found in list,
     *  returns -1 if object not found
     */
    private int find(E e) {

        if (e == null) return -1;

        //create new instance of iterator
        Iterator<E> iterator = iterator();

        int index = 0;

        while (iterator.hasNext()) {
            E currentIndex = iterator.next();

            if (currentIndex.equals(e)) {
                return index;
            }

            index++;
        }

        //target object not found
        return -1;
    }

    /**
     * Resizes the list by 4 indices when full
     */
    private void grow() {

        // increase list by CAPACITY (4)
        E[] newList = (E[]) new Object[objects.length + CAPACITY];

        // copy elements from old array into new one
        for (int i = 0; i < size; i++) {
            newList[i] = objects[i];
        }

        // replace old list with new expanded list
        objects = newList;
    }

    /**
     * Helper method to check if the list is full
     * @return returns true if full, false otherwise
     */
    private boolean fleetCapacityCheck(){
        return size == objects.length;
    }

    /**
     * default list constructor
     */
    public List() {
        objects = (E[]) new Object[CAPACITY]; //cast to E type
        size = 0;
    }

    /**
     * Searches list for target object
     * @param e  object to search for in the list
     * @return returns true if given object is in list,
     * false if not
     */
    public boolean contains(E e) {

        if (e == null) {
            return false;
        }

        for (E current : this) {
            if (current.equals(e)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Add the given object to the list.
     * The size of list is incremented.
     * grow is called after calculation to check if fleet is full
     * @param e the object to list
     */
    public void add(E e) {
        if (size == objects.length) {
            grow();
        }

        objects[size++] = e;
    }

    /**
     * Remove the given object from the list.
     * The size of list is decremented.
     * @param e the vehicle object to remove from list
     */
    public void remove(E e) {

        int index = indexOf(e);

        if (index != -1) {

            objects[index] = objects[size - 1];
            objects[size - 1] = null;

            size--;
        }
    }

    /**
     * check if list is empty
     * @return returns true is list is empty. Return false if not
     */
    public boolean isEmpty() {return size == 0;}

    /**
     * check if list is empty
     * @return returns integer size of list
     */
    public int size() {
        return size;
    }

    /**
     * traversing the list using for each
     */
    @Override
    public Iterator<E> iterator() {
        return new ListIterator(); //calls list iterator
    }

    /**
     * return object at target index
     * @param index target index
     * @return returns object at target index
     */
    public E get(int index) {

        //check if target index is within bounds
        if (index < 0 || index >= size) {

            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        return objects[index];
    }

    /**
     * put object e at the target index
     * @param index index to put object at
     * @param e object to put at index
     */
    public void set(int index, E e) {

        //check if target index is within bounds
        if (index < 0 || index >= size) {

            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        // overwrite the object
        objects[index] = e;
    }

    /**
     * search for the given object
     * @param e target object to search for
     * @return returns index of object if found in list,
     *         returns -1 if object not found
     */
    public int indexOf(E e) {

        if (e == null) return -1;

        if (contains(e)){

            //create new instance of iterator
            Iterator<E> iterator = iterator();

            int index = 0;

            while (iterator.hasNext()) {
                E currentIndex = iterator.next();

                if (currentIndex.equals(e)) {
                    return index;
                }

                index++;
            }
        }

        return -1;
    }

    /**
     * Testbed main for list
     * @param args arguments
     */
    public static void main(String[] args) {

        Fleet fleet = new Fleet();

        // Add vehicles in random order

        fleet.add(new Truck("34123X", new Date(3, 29, 2010), Make.HONDA, 51010, Campus.Cook));

        fleet.add(new Sedan("67155S", new Date(3, 1, 2010), Make.CHEVY, 101230, Campus.Cook));
        fleet.add(new Utility("50682D", new Date(9, 5, 2000), Make.CHEVY, 121305, Campus.Cook));
        fleet.add(new Utility("58718D", new Date(9, 5, 2014), Make.FORD, 121305, Campus.Newark));
        fleet.add(new Utility("57373D", new Date(11, 8, 2012), Make.HONDA, 121305, Campus.Camden));

        Reservation bookings = new Reservation();

        Date bookBegin1 = new Date(9,10,2025);
        Date bookBegin2 = new Date(10,15,2025);
        Date bookEnd1 = new Date(10,18,2025);
        Date bookEnd2 = new Date(10,19,2020);

        Booking b1 = new Booking();
        Booking b2 = new Booking();
        Booking b3 = new Booking();
        b1.setBegin(bookBegin1);
        b1.setEnd(bookEnd1);
        b2.setBegin(bookBegin2);
        b2.setEnd(bookEnd2);
        b3.setBegin(bookBegin1);
        b3.setEnd(bookEnd1);

        b1.setEmployee(Employee.LIM);
        b2.setEmployee(Employee.LIM);
        b3.setEmployee(Employee.KAUR);
        b1.setVehicle(fleet.get(0));
        b2.setVehicle(fleet.get(1));
        b3.setVehicle(fleet.get(1));
        b1.setDropOff(Campus.Newark);
        b2.setDropOff(Campus.Camden);
        b3.setDropOff(Campus.Camden);

        bookings.add(b1);
        bookings.add(b2);

        System.out.println("CONTAINS: "+ bookings.contains(b1));
        System.out.println("CONTAINS: "+ bookings.contains(b2));
        System.out.println("LIST SIZE: "+bookings.size());
        bookings.remove(b1);
        System.out.println("LIST SIZE: "+bookings.size());
        System.out.println("CONTAINS: "+ bookings.contains(b1));
        bookings.remove(b1);
        System.out.println("LIST SIZE: "+bookings.size());
        System.out.println("CONTAINS: "+ bookings.contains(b1));
    }
}