import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegexBoundaryTest {
  @Test
  void validationMatchesTheEntireInput() {
    assertFalse(Validators.isEmail(" user@example.com"));
    assertFalse(Validators.isEmail("user@example.com\n"));
    assertFalse(Validators.isPhoneNumber("123-456-7890extra"));
    assertFalse(Validators.isJavaVariableName("name\n"));
    assertTrue(Validators.isJavaVariableName("_$A0"));
  }

  @Test
  void extractionPreservesRepeatedMatchesAndSurroundingText() {
    assertEquals(List.of("CSC207H1F", "CSC207H1F"),
        Extractor.findCourseCodes("CSC207H1F/CSC207H1F"));
    assertEquals(List.of("207", "207"),
        Extractor.findCourseNumbers("CSC207H1F/CSC207H1F"));
    assertEquals("(***); ***!", Extractor.maskEmails("(a+b@x.ca); c@d.org!"));
  }
}
