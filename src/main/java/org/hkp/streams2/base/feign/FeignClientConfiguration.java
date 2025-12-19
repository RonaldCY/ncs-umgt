package org.hkp.streams2.base.feign;

import feign.Client;
import feign.Request;
import feign.codec.ErrorDecoder;
import org.hkp.streams2.base.security.CustomSSLSocketFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.ConfigurableEnvironment;
public class FeignClientConfiguration {

    @Bean
    public Client feignClient() {
        return new Client.Default(new CustomSSLSocketFactory(), null);
    }
    @Bean
    public static Request.Options requestOptions(ConfigurableEnvironment env){
        int readTimeout = env.getProperty("feign.client.readTimeout", int.class, 900000);
        int connectionTimeout = env.getProperty("feign.client.connectTimeout", int.class, 900000);

        return new Request.Options(connectionTimeout, readTimeout);
    }
    @Bean
    public ErrorDecoder errorDecoder() {
        return new CustomErrorDecoder();
    }
}
