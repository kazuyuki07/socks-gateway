package su.yuk1chan.socksgateway.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.UserDTO;
import su.yuk1chan.socksgateway.dto.UserPatchDTO;
import su.yuk1chan.socksgateway.enums.UserStatus;

import java.util.List;

@FeignClient(name = "producerClient", url = "${spring.client.producer.url}")
public interface UserClient {
    @GetMapping
    PagedResponse<UserDTO> getUsers(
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
            @RequestParam(required = false) UserStatus userStatus
    );

    @PostMapping
    UserDTO addUser(@RequestBody UserDTO userDTO);

    @DeleteMapping("/{userId}")
    void deleteUser(@PathVariable Long userId);

    @PutMapping("/{userId}")
    UserDTO fullUpdateUser(@PathVariable Long userId, @RequestBody UserDTO updatedUser);

    @PatchMapping("/{userId}")
    UserDTO partUpdateUser(@PathVariable Long userId, @RequestBody UserPatchDTO patchedUser);
}
