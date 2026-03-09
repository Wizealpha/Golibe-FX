package dev.golibe_fx.user_profile_microservice.domain.vo;

import dev.golibe_fx.user_profile_microservice.domain.exception.ValidationException;

import java.util.Objects;

public final class Address {
    private final String street;
    private final String city;
    private final String country;

    public Address(String street, String city, String country) {
        if (street == null || street.trim().isEmpty()) {
            throw new ValidationException("Street cannot be empty");
        }
        if (city == null || city.trim().isEmpty()) {
            throw new ValidationException("City cannot be empty");
        }
        if (country == null || country.trim().isEmpty()) {
            throw new ValidationException("Country cannot be empty");
        }
        this.street = street;
        this.city = city;
        this.country = country;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return street + ", " + city + ", " + country;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Address)) return false;
        Address address = (Address) o;
        return Objects.equals(street, address.street) &&
                Objects.equals(city, address.city) &&
                Objects.equals(country, address.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(street, city, country);
    }
}
