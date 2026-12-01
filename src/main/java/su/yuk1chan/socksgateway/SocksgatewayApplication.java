package su.yuk1chan.socksgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients()
public class SocksgatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(SocksgatewayApplication.class, args);
    }

}
