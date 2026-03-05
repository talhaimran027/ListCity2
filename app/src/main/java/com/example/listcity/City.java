package com.example.listcity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<Object> {
    private String city;
    private String province;


    /**
     * Creates a City with a name and province.
     *
     * @param city     the city name
     * @param province the province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    String getCityName() {
        return this.city;
    }

    String getProvinceName() {
        return this.province;
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city)
                && Objects.equals(province, other.province);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

}