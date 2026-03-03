package sn.isi.l3gl.core.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "sn.isi.l3gl.core.repository")
@EntityScan(basePackages = "sn.isi.l3gl.core.entity")
public class CoreConfig {
}
