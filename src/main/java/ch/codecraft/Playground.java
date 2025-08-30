package ch.codecraft;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.h2.tools.RunScript;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@SpringBootApplication
public class Playground {
    public static void main(String[] args) {
        SpringApplication.run(Playground.class, args);
    }
}

@Component
@RequiredArgsConstructor
@Slf4j
class H2ScriptRunner implements ApplicationRunner {
    private final DataSourceProperties dbProps;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        RunScript.execute(dbProps.determineUrl(), dbProps.determineUsername(), dbProps.determinePassword(), "classpath:/test.sql", StandardCharsets.UTF_8, false);
    }
}
