package com.HibernateMappingOneToOne;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfiguration {
	public static SessionFactory sessionFactory;

	public static SessionFactory GetSessionFactory() {
		if (sessionFactory == null) {
			try {
				Configuration configuration = new Configuration();
				configuration.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
				configuration.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/6pmdatabase");
				configuration.setProperty("hibernate.connection.username", "root");
				configuration.setProperty("hibernate.connection.password", "root");
				configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
				configuration.setProperty("hibernate.show_sql", "true");
				configuration.setProperty("hibernate.format_sql", "true");
				configuration.setProperty("hibernate.current_session_context_class", "thread");
				configuration.setProperty("hibernate.hbm2ddl.auto", "create");
				configuration.addAnnotatedClass(PersonEntity.class);
				configuration.addAnnotatedClass(PassPortEntity.class);
				sessionFactory = configuration.buildSessionFactory();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return sessionFactory;
	}
}
