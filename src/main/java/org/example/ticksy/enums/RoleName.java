package org.example.ticksy.enums;

public enum RoleName {
    ADMIN,
    GENERAL_MANAGER,
    DEPARTMENT_MANAGER,
    WATCHER,
    AGENT;

    public String toSpringAuthority(){
        return "ROLE_" + this.name();
    }
}
