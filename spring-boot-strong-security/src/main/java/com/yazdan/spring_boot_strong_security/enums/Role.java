package com.yazdan.spring_boot_strong_security.enums;



public enum Role {

    ADMINISTRATOR,
    STAFF,
    USER;

    public String asAuthority() {
        return "ROLE_" + this.name();
    }
}
