package su.yuk1chan.socksgateway.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.clients.SocksClient;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.SocksDTO;


@RestController
@RequiredArgsConstructor
@RequestMapping("/socks_gateway")
public class SocksGatewayController {
    private final SocksClient socksClient;

    @GetMapping
    public PagedResponse<SocksDTO> getSocks(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String sort
    ) {
        return socksClient.getSocks(page, size, color, sort);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SocksDTO addSocks(@Valid @RequestBody SocksDTO socksDTO) {
        return socksClient.addSocks(socksDTO);
    }

    @DeleteMapping("/{socksId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSocks(@PathVariable Long socksId) {
        socksClient.deleteSocksById(socksId);
    }
}
