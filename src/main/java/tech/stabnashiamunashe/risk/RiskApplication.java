package tech.stabnashiamunashe.risk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;
import tech.stabnashiamunashe.risk.configs.RSAKeyProperties;

@EnableConfigurationProperties({RSAKeyProperties.class})
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@EnableScheduling
@SpringBootApplication
public class RiskApplication {

	public static void main(String[] args) {
		SpringApplication.run(RiskApplication.class, args);
	}

}
