package com.oceanview.resort.model;

import java.util.Objects;

/**
 * Guest details for a reservation.
 */
public class Guest {
    private String name;
    private String address;
    private String contactNumber;

    public Guest() {
    }

    public Guest(String name, String address, String contactNumber) {
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Guest guest = (Guest) o;
        return Objects.equals(name, guest.name)
                && Objects.equals(address, guest.address)
                && Objects.equals(contactNumber, guest.contactNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address, contactNumber);
    }
}
