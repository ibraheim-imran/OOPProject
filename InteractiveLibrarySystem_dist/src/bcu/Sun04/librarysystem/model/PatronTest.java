package bcu.Sun04.librarysystem.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PatronTest {     // 5.3 - fizzah 03 december (create junit test)

	@Test
	public void testEmailStored() {
		Patron patron = new Patron(1, "bob alice", "02020202", "bob@gmail.com");
		assertEquals ("bob@gmail.com", patron.getEmail());
	}
	
	@Test
	public void testGetEmail() {
		Patron patron = new Patron(2, "Robin Hood", "1010101", "Robin@gmail.com");
		assertEquals("Robin@gmail.com", patron.getEmail());
	}

}
