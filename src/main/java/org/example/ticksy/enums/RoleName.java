package org.example.ticksy.enums;

public enum RoleName {
    ADMIN,
    GENERAL_MANAGER,
    DEPARTEMENT_MANAGER,
    WATCHER,
    AGENT;

    public String toSpringAuthority(){
        return "ROLE_" + this.name();
    }
}
