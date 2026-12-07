import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BoxBoundaryTest {
  @Test
  void equalValuesReturnTheFirstObject() {
    String first = new String("same");
    String second = new String("same");
    assertSame(first, Box.max(first, second));
  }

  @Test
  void storingNullMakesTheBoxEmptyAgain() {
    Box<String> box = new Box<>();
    box.set("value");
    box.set(null);
    assertTrue(box.isEmpty());
    assertNull(box.get());
  }
}
