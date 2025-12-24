package com.example.demomaven;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class AtmwithdrawlTest {
	@Test
	void testsufficentBalance() {
		Atmwithdrawl obj1=new Atmwithdrawl(5000);
		obj1.withdraw(4000);
		assertEquals(1000, obj1.balance);
	}
	void testInsufficentBalance() {
		Atmwithdrawl obj1=new Atmwithdrawl(5000);
		assertThrows(ArithmeticException.class, ()-> obj1.withdraw(5000));
	}


}
