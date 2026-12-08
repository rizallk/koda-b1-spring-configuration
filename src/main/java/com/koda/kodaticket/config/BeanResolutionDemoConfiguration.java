package com.koda.kodaticket.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.koda.kodaticket.repositories.InMemoryTicketRepository;
import com.koda.kodaticket.repositories.interfaces.TicketRepository;

@Configuration(proxyBeanMethods = false)
@Profile("dev")
public class BeanResolutionDemoConfiguration {
  @Bean
  public TicketRepository demoTicketRepository() {
    return new InMemoryTicketRepository();
  }
}
