package su.yuk1chan.socksgateway.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.clients.UserClient;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.UserDTO;
import su.yuk1chan.socksgateway.dto.UserPatchDTO;
import su.yuk1chan.socksgateway.enums.UserStatus;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user_gateway")
public class UserGatewayController {
    private final UserClient userClient;

    @GetMapping
    public PagedResponse<UserDTO> getUsers(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(defaultValue = "company") String sort,
            @RequestParam(required = false, name = "first_name") String firstName,
            @RequestParam(required = false, name = "first_names") List<String> firstNames,
            @RequestParam(required = false, name = "last_name") String lastName,
            @RequestParam(required = false, name = "last_names") List<String> lastNames,
            @RequestParam(required = false) String company,
            @RequestParam(required = false, name = "companies") List<String> companies,
            @RequestParam(required = false, name = "phone_number") String phoneNumber,
            @RequestParam(required = false, name = "phone_numbers") List<String> phoneNumbers,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) List<String> emails,
            @RequestParam(required = false) Long roleId,
            @RequestParam(required = false) UserStatus userStatus) {
        return userClient.getUsers(
                page, size, sort,
                firstName, firstNames,
                lastName, lastNames,
                company, companies,
                phoneNumber, phoneNumbers,
                email, emails, roleId,
                userStatus);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO addUser(@Valid @RequestBody UserDTO userDTO) {
        return userClient.addUser(userDTO);
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long userId) {
        userClient.deleteUser(userId);
    }

    @PutMapping("/{userId}")
    public UserDTO fullUpdateUser(@PathVariable Long userId, @Valid @RequestBody UserDTO updatedUser) {
        return userClient.fullUpdateUser(userId, updatedUser);
    }

    @PatchMapping("/{userId}")
    public UserDTO partUpdateUser(@PathVariable Long userId, @Valid @RequestBody UserPatchDTO patchedUser) {
        return userClient.partUpdateUser(userId, patchedUser);
    }
}
