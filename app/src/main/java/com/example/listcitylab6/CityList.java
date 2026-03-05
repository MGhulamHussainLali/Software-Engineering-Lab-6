package com.example.listcitylab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps the list of cities
 * @author ghulamhussain
 * @version 1.0
 * @see City
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city the candidate city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        if (this.cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        this.cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return the sorted list of cities
     */
    public List<City> getCities() {
        List<City> list = this.cities;
        Collections.sort(list);
        return list;
    }
    /**
     * This checks if a city exists in the list
     * @param city the city to check
     * @return true if the city exists, false otherwise
     */
    public Boolean hasCity(City city)
    {
        if (this.cities.contains(city)) {
            return true;
        }
        return false;
    }

    /**
     * This removes a city from the list if it exists else throws an exception
     * @param city
     */
    public void delete(City city)
    {
        if (hasCity(city))
        {this.cities.remove(city);}
        else
        {throw new IllegalArgumentException();}

    }
    /**
     * This returns the number of cities in the list
     * @return the number of cities in the list
     */
    public int countCities()
    {
        return this.cities.size();
    }


}