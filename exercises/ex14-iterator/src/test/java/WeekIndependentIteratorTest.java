import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;
import org.junit.jupiter.api.Test;

class WeekIndependentIteratorTest {
  @Test
  void eachIteratorHasIndependentPosition() {
    Week week = new Week();
    Iterator<String> first = week.iterator();
    Iterator<String> second = week.iterator();
    assertTrue(first.hasNext());
    assertTrue(first.hasNext());
    assertEquals("Sunday", first.next());
    assertEquals("Monday", first.next());
    assertEquals("Sunday", second.next());
    for (int i = 2; i < 7; i++) {
      first.next();
    }
    assertFalse(first.hasNext());
    assertTrue(second.hasNext());
    assertEquals("Sunday", week.iterator().next());
  }
}
