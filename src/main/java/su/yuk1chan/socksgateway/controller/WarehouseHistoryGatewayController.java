package su.yuk1chan.socksgateway.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.clients.WarehouseHistoryClient;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.WarehouseHistoryDTO;
import su.yuk1chan.socksgateway.enums.Event;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/warehouse_history_gateway")
public class WarehouseHistoryGatewayController {
    private final WarehouseHistoryClient warehouseHistoryClient;

    @GetMapping
    public PagedResponse<WarehouseHistoryDTO> getWarehouseHistory(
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
            @RequestParam(required = false, name = "min_date") @DateTimeFormat(pattern = "dd.MM.yyyy") LocalDate minDate,
            @RequestParam(required = false, name = "max_date") @DateTimeFormat(pattern = "dd.MM.yyyy") LocalDate maxDate) {

        return warehouseHistoryClient.getHistory(
                page, size, sort, event, color,
                minCottonPart, maxCottonPart,
                minQuantity, maxQuantity,
                minCurrentQuantity, maxCurrentQuantity,
                warehouseIdList,
                minDate, maxDate
        );
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public WarehouseHistoryDTO writeHistory(@Valid @RequestBody WarehouseHistoryDTO warehouseHistoryDTO) {
        return warehouseHistoryClient.writeHistory(warehouseHistoryDTO);
    }
}
