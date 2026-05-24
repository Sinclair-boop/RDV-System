package com.pkfrc.RDVSystem;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@ActiveProfiles("dev")
@TestPropertySource(properties = "JWT_SECRET=5367566859703373367639792F423F452848284D6251655468576D5A71347437")
class RdvSystemApplicationTests {

	@Test
	void contextLoads() {
	}

}
