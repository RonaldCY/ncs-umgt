package org.hkp.streams2.labelling;

import com.ulisesbocchio.jasyptspringboot.annotation.EncryptablePropertySource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
@EncryptablePropertySource({"classpath:application.yaml"})
public class Application {

	public static void main(String[] args) {
		TimeZone timeZone = TimeZone.getTimeZone("GMT+8");
		TimeZone.setDefault(timeZone);
		SpringApplication.run(Application.class, args);
	}

}
