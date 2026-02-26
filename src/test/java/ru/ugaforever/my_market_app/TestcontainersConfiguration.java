package ru.ugaforever.my_market_app;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;
import ru.ugaforever.my_market_app.config.MySqlTestcontainer;

@Import(MySqlTestcontainer.class)
@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfiguration {

}
