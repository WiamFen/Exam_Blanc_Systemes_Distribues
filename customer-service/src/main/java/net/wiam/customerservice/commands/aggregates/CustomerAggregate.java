package net.wiam.customerservice.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.wiam.customerservice.commands.commands.AddCustomerCommand;
import net.wiam.customerservice.events.CustomerCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private String address;
    private String email;
    private String phone;

    protected CustomerAggregate() {
        // Constructeur utilisé par Axon pour reconstruire l'Aggregate
    }

    @CommandHandler
    public CustomerAggregate(AddCustomerCommand command) {
        log.info("Handling AddCustomerCommand for customer ID: {}", command.getId());

        if (command.getName() == null || command.getName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (command.getEmail() == null || command.getEmail().isBlank()) {
            throw new IllegalArgumentException("Customer email is required");
        }

        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getId(),
                command.getName(),
                command.getAddress(),
                command.getEmail(),
                command.getPhone()
        ));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        log.info("Applying CustomerCreatedEvent for customer ID: {}", event.getId());
        this.id = event.getId();
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }
}
