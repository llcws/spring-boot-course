package top.zjl.week1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

/**
 * Hello world!
 *
 * @author zjl
 */
@SpringBootApplication
@RestController
public class Application {
    public static void main( String[] args )
    {
        SpringApplication.run(Application.class,args);
    }
}