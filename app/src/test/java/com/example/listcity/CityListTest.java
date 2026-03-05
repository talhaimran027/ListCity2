package com.example.listcity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();

        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        // Edmonton should be first initially
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        // Add a city that sorts before Edmonton
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        // Now Charlottetown should be at index 0, Edmonton at index 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCityTrue() {
        CityList cityList = mockCityList();
        // different object but same values -> should be true because equals/hashCode implemented
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
    }

    @Test
    void testHasCityFalse() {
        CityList cityList = mockCityList();
        assertFalse(cityList.hasCity(new City("Regina", "Saskatchewan")));
    }

    @Test
    void testDeleteRemovesCity() {
        CityList cityList = mockCityList();
        City toDelete = new City("Edmonton", "Alberta");

        assertTrue(cityList.hasCity(toDelete));
        cityList.delete(toDelete);

        assertFalse(cityList.hasCity(toDelete));
        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteThrowsException() {
        CityList cityList = mockCityList();

        City notInList = new City("Calgary", "Alberta");
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(notInList));
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());

        cityList.add(new City("Regina", "Saskatchewan"));
        cityList.add(new City("Charlottetown", "Prince Edward Island"));

        assertEquals(3, cityList.countCities());
    }
}
