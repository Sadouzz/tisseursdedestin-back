package com.maister.tisseursdedestin.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Configuration;

/**
 * Adapte automatiquement HikariCP / pgjdbc pour PostgreSQL managé (Neon -pooler / PgBouncer, Render) :
 * - force currentSchema=public pour éviter "Default catalog/schema: .../unknown" sous PgBouncer
 * - désactive les prepared statements serveur (prepareThreshold=0) incompatibles avec le pooling transactionnel.
 */
@Configuration
public class PostgresDataSourceConfig implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof HikariDataSource hikari) {
            String url = hikari.getJdbcUrl();
            if (url != null && url.startsWith("jdbc:postgresql:")) {
                if (!url.contains("currentSchema=")) {
                    hikari.addDataSourceProperty("currentSchema", "public");
                }
                if (!url.contains("prepareThreshold=")) {
                    hikari.addDataSourceProperty("prepareThreshold", "0");
                }
            }
        }
        return bean;
    }
}
