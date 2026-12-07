import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class NumberTriangleStructureTest {
  @TempDir Path directory;

  private static NumberTriangle child(NumberTriangle node, String side) throws Exception {
    Field field = NumberTriangle.class.getDeclaredField(side);
    field.setAccessible(true);
    return (NumberTriangle) field.get(node);
  }

  @Test
  void adjacentParentsShareTheSameChildObject() throws Exception {
    Path file = directory.resolve("triangle.txt");
    Files.writeString(file, "1\n2 3\n4 5 6\n");
    NumberTriangle top = NumberTriangle.loadTriangle(file.toString());
    NumberTriangle left = child(top, "left");
    NumberTriangle right = child(top, "right");
    NumberTriangle shared = child(left, "right");
    assertSame(shared, child(right, "left"));
    shared.setLeft(new NumberTriangle(99));
    assertEquals(99, top.retrieve("lrl"));
    assertEquals(99, top.retrieve("rll"));
    assertFalse(top.isLeaf());
    assertTrue(child(left, "left").isLeaf());
    assertTrue(child(right, "right").isLeaf());
  }

  @Test
  void singleRowWithANegativeValueIsALeaf() throws IOException {
    Path file = directory.resolve("single.txt");
    Files.writeString(file, "-7\n");
    NumberTriangle top = NumberTriangle.loadTriangle(file.toString());
    assertEquals(-7, top.retrieve(""));
    assertTrue(top.isLeaf());
  }

  @Test
  void missingFilePropagatesAnIoException() {
    assertThrows(IOException.class,
        () -> NumberTriangle.loadTriangle(directory.resolve("missing.txt").toString()));
  }
}
