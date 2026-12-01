package su.yuk1chan.socksgateway.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class SocksDTO {
    @NotBlank(message = "Цвет не должен быть пустым")
    @Pattern(regexp = "[a-zA-z]+", message = "Неправильный цвет")
    private String color;

    @NotNull(message = "Процент хлопка не должен быть пустым")
    @Min(value = 0, message = "Процент хлопка не может быть отрицательным")
    @Max(value = 100, message = "Процент хлопка не должен привышать 100")
    private Integer cottonPart;
}
