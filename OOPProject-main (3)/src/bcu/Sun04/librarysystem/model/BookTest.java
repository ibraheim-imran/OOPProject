package bcu.Sun04.librarysystem.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BookTest {    // 5.3 - fizzah 03 december (create junit test)
	
	@Test
	public void testPublisherStored() {
		Book book = new Book(1, "Harry Potter", "J.K. Rowling", "1997", "Bloombury");
		assertEquals("Bloombury", book.getPublisher());
	}
	
	@Test
	public void testSetPublisher() {
		Book book = new Book(1, "Harry Potter", "J.K. Rowling", "1997", "Bloombury");
		book.setPublisher("bob");
		assertEquals("bob", book.getPublisher());
	}



}
