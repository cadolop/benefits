package com.olimpica.benefits;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.mock.jndi.SimpleNamingContextBuilder;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class BenefitApplicationTests {

	private InitialContext initContext;

	@BeforeEach
	public void init() throws Exception {
		SimpleNamingContextBuilder.emptyActivatedContextBuilder();
		this.initContext = new InitialContext();
	}

	@Test
	public void whenMockJndiDataSource_thenReturnJndiDataSource() throws Exception {
		this.initContext.bind("jdbc/sqlserver", new DriverManagerDataSource("jdbc:h2:mem:testdb"));
		DataSource ds = (DataSource) this.initContext.lookup("jdbc/sqlserver");

		assertNotNull(ds.getConnection());
	}

	@AfterEach
	public void tearDown() throws Exception {
		if (this.initContext != null) {
			this.initContext.close();
			this.initContext = null;
		}
	}

}
