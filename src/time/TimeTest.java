package time;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class TimeTest {

	@Test
	void testGetTotalSecondsGood() {
		int seconds = Time.getTotalSeconds("05:05:05");
		assertTrue(seconds == 18305, "The seconds were not calculated properly.");
	}

	@Test
	void testGetTotalSecondsBad() {
		assertThrows(StringIndexOutOfBoundsException.class, () -> {
			Time.getTotalSeconds("10:00");
		});
	}
	
	@Test
	void testGetTotalSecondsBoundary() {
		int seconds = Time.getTotalSeconds("24:00:00");
		assertFalse(seconds <= 86399, "Time should be under 24 hours.");
	}

	@Test
	void testGetSecondsGood() {
		int seconds = Time.getSeconds("04:42:53");
		assertTrue(seconds == 53, "Seconds were not parsed correctly.");
	}
	
	@Test
	void testGetSecondsBad() {
		int seconds = Time.getSeconds("12:53:42");
		assertFalse(seconds == 53, "Incorrect time parsed.");
	}
	
	@Test
	void testGetSecondsBoundary() {
		int seconds = Time.getSeconds("10:00:60");
		assertFalse(seconds <= 59, "Seconds are out of bounds.");
	}

	@ParameterizedTest
	@ValueSource(strings = {"03:42:55", "21:42:24", "13:42:45"})
	void testGetTotalMinutes(String candidate) {
		int minutes = Time.getTotalMinutes(candidate);
		assertTrue(minutes == 42, "Minutes not parsed correctly.");
	}
	
	@Test
	void testGetTotalMinutesBad() {
		assertThrows(NumberFormatException.class, () -> {
			Time.getSeconds("05:042:24");
		});
	}

	@Test
	void testGetTotalHoursGood() {
		int hours = Time.getTotalHours("13:42:45");
		assertTrue(hours == 13, "Hours not parsed correctly.");
	}
	
	@Test
	void testGetTotalHoursBad() {
		int hours = Time.getTotalHours("07:15:53");
		assertFalse(hours == 19, "Incorrect time parsed.");
	}
	
	@Test
	void testGetTotalHoursBoundary() {
		int hours = Time.getTotalHours("00:00:00");
		assertTrue(hours == 0, "Hours not parsed correctly.");
	}
	
	@Test
	void testGetMillisecondsBad() {
		assertThrows(NumberFormatException.class, () -> {
			Time.getMilliseconds("13:45:42:004");
		});
	}
	
	@Test
	void testGetTotalMilliseconds() {
		int milliseconds = Time.getTotalMilliseconds("12:05:05:05");
		assertTrue(milliseconds == 43505005, "Milliseconds not parsed correctly");
	}


}
