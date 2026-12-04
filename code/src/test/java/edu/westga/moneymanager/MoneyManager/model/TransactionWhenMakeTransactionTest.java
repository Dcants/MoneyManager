package edu.westga.moneymanager.MoneyManager.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

/**
 * Test class for the six parameter constructor of the Transaction class.
 *
 * @author Demetrius McCants
 * @version 1.0
 */
public class TransactionWhenMakeTransactionTest {

	@Test
	public void testWhenCreatingValidTransaction() {
		Transaction testTransaction = new Transaction(7.06, LocalDateTime.of(2026, 12, 25, 16, 30), "This is a test.",
				TypeOfTransaction.EXPENSE, Category.SHOPPING, Recurrence.ONE_TIME);
		assertEquals(7.06, testTransaction.getAmount(), .001);
		assertEquals(LocalDateTime.of(2026, 12, 25, 16, 30), testTransaction.getDateTime());
		assertEquals("This is a test.", testTransaction.getItem());
		assertEquals(TypeOfTransaction.EXPENSE, testTransaction.getType());
		assertEquals(Category.SHOPPING, testTransaction.getCategory());
		assertEquals(Recurrence.ONE_TIME, testTransaction.getRecurrence());
		assertEquals("[ONE_TIME][SHOPPING][EXPENSE] 12/25/2026 04:30 PM | $7.06 - This is a test.", testTransaction.toString());
	}

	@Test
	public void testWhenCreatingTransactionWithInvalidAmount() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Transaction(-5.50, LocalDateTime.now(), "test", TypeOfTransaction.EXPENSE, Category.GROCERIES, Recurrence.ONE_TIME);
		});
	}

	@Test
	public void testWhenCreatingTransactionWithNullItem() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Transaction(5.50, LocalDateTime.now(), null, TypeOfTransaction.EXPENSE, Category.GROCERIES, Recurrence.ONE_TIME);
		});
	}

	@Test
	public void testWhenCreatingTransactionWithEmptyItem() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Transaction(5.50, LocalDateTime.now(), "", TypeOfTransaction.EXPENSE, Category.GROCERIES, Recurrence.ONE_TIME);
		});
	}

	@Test
	public void testWhenCreatingTransactionWithNullType() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Transaction(5.50, LocalDateTime.now(), "test", null, Category.GROCERIES, Recurrence.ONE_TIME);
		});
	}

	@Test
	public void testWhenCreatingTransactionWithNullCategory() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Transaction(5.50, LocalDateTime.now(), "test", TypeOfTransaction.EXPENSE, null, Recurrence.ONE_TIME);
		});
	}

	@Test
	public void testWhenCreatingTransactionWithNullRecurrence() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Transaction(5.50, LocalDateTime.now(), "test", TypeOfTransaction.EXPENSE, Category.GROCERIES, null);
		});
	}

}
