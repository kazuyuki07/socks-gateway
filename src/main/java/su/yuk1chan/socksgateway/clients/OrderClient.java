package su.yuk1chan.socksgateway.clients;

import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.dto.OrderCreateDTO;
import su.yuk1chan.socksgateway.dto.OrderDTO;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name = "orderClient", url = "${spring.client.order.url}")
public interface OrderClient {
    @GetMapping
    PagedResponse<OrderDTO> getOrders(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String orderNumber,
            @RequestParam(required = false) List<Long> producerIds,
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) List<Long> socksIds,
            @RequestParam(required = false) Integer minQuantity,
            @RequestParam(required = false) Integer maxQuantity,
            @RequestParam(required = false) LocalDate createdAt,
            @RequestParam(defaultValue = "-created_at") String sort
    );

    @PostMapping
    OrderDTO createNewOrder(@Valid @RequestBody OrderCreateDTO orderCreateDTO);

    @PutMapping("/{orderId}")
    OrderDTO fullUpdateOrderById(@PathVariable Long orderId, @Valid @RequestBody OrderDTO orderDTO);

    @PatchMapping("/{orderId}")
    OrderDTO partUpdateOrderById(@PathVariable Long orderId, @Valid @RequestBody OrderDTO orderDTO);

    @DeleteMapping("/{orderId}")
    void deleteByOrderById(@PathVariable Long orderId);
}
