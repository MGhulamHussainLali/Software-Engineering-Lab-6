package com.example.listcitylab6;

/**
 * This is a class that describes a city and its province.
 * @author ghulamhussain
 * @version 1.0
 * @since 2026-05-03
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * This constructor creates a new City object
     * @param city describes the city name
     * @param province describes the province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This method returns the city name
     * @return city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * This method returns the province name
     * @return province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * This method compares two cities alphabetically by city name
     * @param other the other city to compare to
     * @return negative if this city comes first, positive if second, 0 if equal
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());

    }
    /**
     * This method compares values of two objects
     * @param obj the other object to compare to
     * @return true if equal, false if not
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City other = (City) obj;
        return this.city.equals(other.getCityName()) &&
                this.province.equals(other.getProvinceName());
    }
}