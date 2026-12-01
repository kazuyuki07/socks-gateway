package su.yuk1chan.socksgateway.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.WarehouseDTO;

@FeignClient(name = "warehouseClient", url = "${spring.client.warehouse.url}")
public interface WarehouseClient {

    @GetMapping
    PagedResponse<WarehouseDTO> getWarehouse(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String sort);

    @PostMapping
    WarehouseDTO createNewWarehouse(@RequestBody WarehouseDTO warehouseDTO);

    @PutMapping("/{warehouseId}")
    WarehouseDTO fullUpdateWarehouse(@PathVariable Long warehouseId, @RequestBody WarehouseDTO warehouseDTO);

    @PatchMapping("/{warehouseId}")
    WarehouseDTO partUpdateWarehouse(@PathVariable Long warehouseId, @RequestBody WarehouseDTO warehouseDTO);

    @DeleteMapping("/{warehouseId}")
    void deleteWarehouseById(@PathVariable Long warehouseId);
}
