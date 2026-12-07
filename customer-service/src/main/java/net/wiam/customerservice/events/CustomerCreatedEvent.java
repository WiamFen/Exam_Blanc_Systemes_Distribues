package net.wiam.customerservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class CustomerCreatedEvent {
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
}

