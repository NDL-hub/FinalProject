package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
       AB, BC, MB, NB, NL, NS, ON, PE, QC, SK
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        this.streetNo = streetNo;
        this.street = street;
        this.city = city;
        this.province = province;
        this.postalCode = postalCode;
    }

    public static boolean isPortalCodeValid(String postalCode) {
        if (postalCode.length() == 6) {
            for (int i = 0; i < postalCode.length(); i++) {
                i++;
            }
            for (int i = 1; i < postalCode.length(); i++) {
                i++;
            }
            return true;
        }
        return boolean;
    }

}
