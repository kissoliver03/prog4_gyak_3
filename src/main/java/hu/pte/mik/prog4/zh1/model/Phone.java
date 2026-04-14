package hu.pte.mik.prog4.zh1.model;

import java.util.Objects;

public class Phone {
    Long id;
    String manufacturer;
    String type;
    String imei;

    public Phone() {
    }

    public Phone(Long id, String manufacturer, String type, String imei) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.type = type;
        this.imei = imei;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImei() {
        return imei;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return Objects.equals(id, phone.id) && Objects.equals(manufacturer, phone.manufacturer) && Objects.equals(type, phone.type) && Objects.equals(imei, phone.imei);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, manufacturer, type, imei);
    }

    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", manufacturer='" + manufacturer + '\'' +
                ", type='" + type + '\'' +
                ", imei='" + imei + '\'' +
                '}';
    }
}
