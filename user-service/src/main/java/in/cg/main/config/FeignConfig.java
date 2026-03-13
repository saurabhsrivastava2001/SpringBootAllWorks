package in.cg.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class FeignConfig {
	@Primary
	@Bean
	public ErrorDecoder errorDecoder() {
		return new ErrorDecoder.Default();
	}
}
