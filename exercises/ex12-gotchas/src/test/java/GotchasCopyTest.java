import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GotchasCopyTest {
  @Test
  void raggedRowsAreIndependentInBothDirections() {
    int[][] original = {{1, 2}, {}, {3}};
    int[][] copy = Gotchas.deepCopy(original);
    assertArrayEquals(original, copy);
    assertNotSame(original, copy);
    assertNotSame(original[1], copy[1]);
    original[0][0] = 99;
    assertEquals(1, copy[0][0]);
    copy[2][0] = 88;
    assertEquals(3, original[2][0]);
    assertEquals(0, Gotchas.deepCopy(new int[0][]).length);
  }
}
