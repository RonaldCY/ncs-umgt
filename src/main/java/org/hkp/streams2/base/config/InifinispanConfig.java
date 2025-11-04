package org.hkp.streams2.base.config;

import org.infinispan.client.hotrod.RemoteCacheManager;
import org.infinispan.client.hotrod.configuration.ConfigurationBuilder;
import org.infinispan.client.hotrod.impl.ConfigurationProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class InifinispanConfig {

    @Value("${cache.url}")
    private String cacheUrl;

    @Value("${cache.username}")
    private String cacheUserName;

    @Value("${cache.password}")
    private String cachePassword;

    @Value("${cache.servername}")
    private String cacheServerName;

    @Value("${cache.port}")
    private String cachePort;

    @Bean
    public RemoteCacheManager getRemoteCache(){
        ConfigurationBuilder builder = new ConfigurationBuilder();
        builder.addServer()
                .host(cacheUrl)
                .port(Integer.parseInt(cachePort))
                .security().authentication()
                .username(cacheUserName)
                .password(cachePassword)
                .realm("default")
                .saslMechanism("SCRAM-SHA-512");

        Properties properties = new Properties();
        properties.setProperty("infinispan.client.hotrod.server_name", "streams2-cache-hkpf-streams2-p2-uat.apps.ocp002klngc.hpf.gov.hk");
        properties.setProperty("infinispan.client.hotrod.use_topology_for_initial_servers", "false");

        properties.setProperty("infinispan.client.hotrod.client_intelligence", "BASIC");

        builder.withProperties(properties);

        builder.connectionPool().maxActive(200).maxWait(1500);

        RemoteCacheManager cacheManager = new RemoteCacheManager(builder.build());
        
        return cacheManager;
    }
}
