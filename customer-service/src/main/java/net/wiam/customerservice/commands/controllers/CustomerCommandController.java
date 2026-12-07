package net.wiam.customerservice.commands.controllers;

import net.wiam.customerservice.commands.commands.AddCustomerCommand;
import net.wiam.customerservice.commands.dtos.addCustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/customers")
public class CustomerCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public CustomerCommandController(
            CommandGateway commandGateway,
            EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<Void> addNewCustomer(
            @RequestBody addCustomerRequestDTO requestDTO) {

        return commandGateway.send(new AddCustomerCommand(
                UUID.randomUUID().toString(),
                requestDTO.name(),
                requestDTO.address(),
                requestDTO.email(),
                requestDTO.phone()
        ));
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception) {
        return exception.getMessage();
    }

    @GetMapping("/events/{customerId}")
    public Stream eventStore(@PathVariable String customerId) {
        return eventStore.readEvents(customerId).asStream();
    }
}
