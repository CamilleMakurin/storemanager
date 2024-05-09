package com.storemanager.test;

import com.storemanager.test.config.DaoConfig;
import com.storemanager.test.config.DatasourceConfig;
import com.storemanager.test.config.SpringConfig;
import com.storemanager.test.config.ValidatorConfig;
import io.cucumber.spring.CucumberContextConfiguration;
import org.junit.runner.RunWith;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

@CucumberContextConfiguration
@SpringBootTest(classes = {SpringConfig.class, DatasourceConfig.class, ValidatorConfig.class, DaoConfig.class})
public class SpringCucumberTest {
}
