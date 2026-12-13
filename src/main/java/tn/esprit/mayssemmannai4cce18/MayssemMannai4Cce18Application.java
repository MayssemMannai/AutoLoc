package tn.esprit.mayssemmannai4cce18;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableScheduling
public class MayssemMannai4Cce18Application {

	public static void main(String[] args) {
		SpringApplication.run(MayssemMannai4Cce18Application.class, args);
	}

}
