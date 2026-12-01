package su.yuk1chan.socksgateway.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.WarehouseHistoryDTO;
import su.yuk1chan.socksgateway.enums.Event;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name = "warehouseHistoryClient", url = "${spring.client.warehouse_history.url}")
public interface WarehouseHistoryClient {
    @GetMapping
    PagedResponse<WarehouseHistoryDTO> getHistory(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(defaultValue = "-date") String sort,
            @RequestParam(required = false) Event event,
            @RequestParam(required = false) List<String> color,
            @RequestParam(required = false, name = "min_cotton_part") Integer minCottonPart,
            @RequestParam(required = false, name = "max_cotton_part") Integer maxCottonPart,
            @RequestParam(required = false, name = "min_quantity") Integer minQuantity,
            @RequestParam(required = false, name = "max_quantity") Integer maxQuantity,
            @RequestParam(required = false, name = "min_current_quantity") Integer minCurrentQuantity,
            @RequestParam(required = false, name = "max_current_quantity") Integer maxCurrentQuantity,
            @RequestParam(required = false, name = "warehouse_id_list") List<Long> warehouseIdList,
            @RequestParam(required = false, name = "min_date") LocalDate minDate,
            @RequestParam(required = false, name = "max_date") LocalDate maxDate
    );

    @PostMapping
    WarehouseHistoryDTO writeHistory(@RequestBody WarehouseHistoryDTO warehouseHistoryDTO);
}
