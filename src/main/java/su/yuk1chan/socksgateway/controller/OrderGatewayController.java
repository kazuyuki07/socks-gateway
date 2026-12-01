package su.yuk1chan.socksgateway.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.clients.OrderClient;
import su.yuk1chan.socksgateway.dto.OrderCreateDTO;
import su.yuk1chan.socksgateway.dto.OrderDTO;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order_gateway")
public class OrderGatewayController {
    private final OrderClient orderClient;

    @GetMapping
    public PagedResponse<OrderDTO> getOrders(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String orderNumber,
            @RequestParam(required = false) List<Long> producerIds,
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) List<Long> socksIds,
            @RequestParam(required = false) Integer minQuantity,
            @RequestParam(required = false) Integer maxQuantity,
            @RequestParam(required = false) LocalDate createdAt,
            @RequestParam(defaultValue = "-created_at") String sort) {
        return orderClient.getOrders(
                page,
                size,
                orderNumber,
                producerIds,
                status,
                socksIds,
                minQuantity,
                maxQuantity,
                createdAt,
                sort
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDTO createNewOrder(@Valid @RequestBody OrderCreateDTO orderCreateDTO) {
        return orderClient.createNewOrder(orderCreateDTO);
    }

    @PutMapping("/{orderId}")
    public OrderDTO fullUpdateOrderById(@PathVariable Long orderId, @Valid @RequestBody OrderDTO orderDTO){
        return orderClient.fullUpdateOrderById(orderId, orderDTO);
    }

    @PatchMapping("/{orderId}")
    public OrderDTO partUpdateOrderById(@PathVariable Long orderId, @Valid @RequestBody OrderDTO orderDTO){
        return orderClient.partUpdateOrderById(orderId, orderDTO);
    }

    @DeleteMapping("/{orderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByOrderById(@PathVariable Long orderId){
        orderClient.deleteByOrderById(orderId);
    }
}
