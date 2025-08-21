package lab.springboot.springboothelm.config;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Log4j2
@Configuration
public class SlowStartConfig {

    @Value("${app.simulateSlowStartMillis}")
    private long slowStartTime;

    @Bean
    public ApplicationRunner slowStartApplicationRunner() {
        return args -> {
            if (slowStartTime > 0) {
                try {
                    Thread.sleep(slowStartTime);
                } catch (InterruptedException e) {
                    log.error(e.getMessage());
                }
            }
        };
    }

}
