package su.yuk1chan.socksgateway.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import su.yuk1chan.socksgateway.enums.UserStatus;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class UserPatchDTO {
    private String firstName;
    private String lastName;
    private String company;

    @Pattern(
            regexp = "^\\+\\d{11,15}$",
            message = "Некоректный номер телефона. Номер должен быть в формате +7XXXXXXXXXX"
    )
    private String phoneNumber;

    @Email(message = "Email-адрес некорректен")
    private String email;
    private UserStatus status;
    private RoleDTO role;
}
