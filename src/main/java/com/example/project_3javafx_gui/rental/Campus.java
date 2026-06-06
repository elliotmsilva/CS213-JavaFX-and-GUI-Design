package com.example.project_3javafx_gui.rental;
import com.example.project_3javafx_gui.rental.*;

/**
 * An enumerator class defining the five possible campuses a vehicle may be
 * booked from or returned to.
 *
 * @author Elliot Silva
 */
public enum Campus {
    Livingston("New Brunswick"),
    Busch("New Brunswick"),
    Cook("New Brunswick"),
    Camden("Camden"),
    Newark("Newark");

    private final String city;

    /**
     * Creates a campus object with the respective city
     * @param city the city of the campus
     */
    Campus(String city) {
        this.city = city;
    }

    /**
     * Return the string version of the campus object
     * @return string with format "Campus:City"
     */
    @Override
    public String toString() {
        return this.name();
    }

    /**
     * Gets the city of a campus
     * @return returns string of city name
     */
    public String getCity() {
        return city;
    }
}