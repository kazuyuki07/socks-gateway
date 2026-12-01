package su.yuk1chan.socksgateway.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class WarehouseDTO {
    @NotNull(message = "Содержание склада не может быть пустым")
    private List<WarehouseContentDTO> warehouseContents;

    @NotNull(message = "ID пользователя не может быть пустым")
    private Long userId;
}
