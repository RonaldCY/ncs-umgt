package org.hkp.streams2.base.config;

import org.infinispan.client.hotrod.RemoteCacheManager;
import org.infinispan.client.hotrod.configuration.ConfigurationBuilder;
import org.infinispan.client.hotrod.impl.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InifinispanConfig {
    @Bean
    public RemoteCacheManager getRemoteCache(){
        ConfigurationBuilder builder = new ConfigurationBuilder();
        builder.addServer()
//                .host("127.0.0.1")
//                .port(ConfigurationProperties.DEFAULT_HOTROD_PORT)
//                .addServer()
                .host("127.0.0.1")
                .port(ConfigurationProperties.DEFAULT_HOTROD_PORT)
                .security().authentication()
                .username("myuser")
                .password("changeme")
                .realm("default")
                .saslMechanism("SCRAM-SHA-512");
        RemoteCacheManager cacheManager = new RemoteCacheManager(builder.build());
        return cacheManager;
    }
}
