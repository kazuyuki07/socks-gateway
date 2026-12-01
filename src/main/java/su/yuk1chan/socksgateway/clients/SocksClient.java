package su.yuk1chan.socksgateway.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.socksgateway.dto.PagedResponse;
import su.yuk1chan.socksgateway.dto.SocksDTO;

@FeignClient(name = "socksClient", url = "${spring.client.socks.url}")
public interface SocksClient {
    @GetMapping
    PagedResponse<SocksDTO> getSocks(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String sort
    );

    @PostMapping()
    SocksDTO addSocks(@RequestBody SocksDTO incomeDTO);

    @DeleteMapping("/{socksId}")
    void deleteSocksById(@PathVariable Long socksId);
}
