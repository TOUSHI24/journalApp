package net.engineeringdigest.journalApp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class JournalAppApplicationTests {

	@Test
	void contextLoads() {
        System.out.println(org.springframework.security.core.SpringSecurityCoreVersion.getVersion());
	}

}
