package dev.kelvyn.pulsedesk_api.customer.enums;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum CustomerStatus {
    ACTIVE,
    DEACTIVATED,
    SUSPEND,
    DELETED;
}