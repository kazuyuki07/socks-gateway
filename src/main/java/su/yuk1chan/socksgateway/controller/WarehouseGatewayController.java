package su.yuk1chan.socksgateway.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.clients.WarehouseClient;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.WarehouseDTO;

@RestController
@RequiredArgsConstructor
@RequestMapping("/warehouse_gateway")
public class WarehouseGatewayController {
    private final WarehouseClient warehouseClient;

    @GetMapping
    public PagedResponse<WarehouseDTO> getWarehouse(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String sort) {
        return warehouseClient.getWarehouse(page, size, userId, sort);
    }

    @PostMapping
    public WarehouseDTO createNewWarehouse(@RequestBody WarehouseDTO warehouseDTO) {
       return warehouseClient.createNewWarehouse(warehouseDTO);
    }

    @PutMapping("/{warehouseId}")
    public WarehouseDTO fullUpdateWarehouse(@PathVariable Long warehouseId, @RequestBody WarehouseDTO warehouseDTO) {
        return warehouseClient.fullUpdateWarehouse(warehouseId, warehouseDTO);
    }

    @PatchMapping("/{warehouseId}")
    public WarehouseDTO partUpdateWarehouse(@PathVariable Long warehouseId, @RequestBody WarehouseDTO warehouseDTO) {
        return warehouseClient.partUpdateWarehouse(warehouseId, warehouseDTO);
    }

    @DeleteMapping("/{warehouseId}")
    public void deleteWarehouseById(@PathVariable Long warehouseId) {
        warehouseClient.deleteWarehouseById(warehouseId);
    }
}
