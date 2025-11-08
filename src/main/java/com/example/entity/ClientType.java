
package com.example.entity;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(name = "clientType")
@XmlEnum
public enum ClientType {
    @XmlEnumValue("INDIVIDUAL")
    INDIVIDUAL("INDIVIDUAL"),
    
    @XmlEnumValue("CORPORATE")
    CORPORATE("CORPORATE"),
    
    @XmlEnumValue("VIP")
    VIP("VIP");

    private final String value;

    ClientType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ClientType fromValue(String v) {
        for (ClientType c: ClientType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
