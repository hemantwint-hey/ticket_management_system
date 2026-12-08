package org.example.ticksy.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TicketStatusName {
    OPEN("open"),
    IN_PROGRESS("in-progress"),
    RESOLVED("resolved"),
    CLOSED("closed"),
    NOT_APPLICABLE("not-applicable");

    private final String dbValue;
}
