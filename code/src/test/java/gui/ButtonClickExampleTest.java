package gui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Test;

class ButtonClickExampleTest {
  @Test
  void cancelClearsBothNamesAndWorksAgainAfterEditing() throws Exception {
    SwingUtilities.invokeAndWait(
        () -> {
          JPanel panel = ButtonClickExample.buildPanel();
          JTextField firstName = (JTextField) ((JPanel) panel.getComponent(0)).getComponent(1);
          JTextField lastName = (JTextField) ((JPanel) panel.getComponent(1)).getComponent(1);
          JButton cancel = (JButton) ((JPanel) panel.getComponent(2)).getComponent(1);
          assertEquals("Cancel", cancel.getText());
          firstName.setText("Ada");
          lastName.setText("Lovelace");
          cancel.doClick();
          assertEquals("", firstName.getText());
          assertEquals("", lastName.getText());
          firstName.setText("Grace");
          lastName.setText("Hopper");
          cancel.doClick();
          assertEquals("", firstName.getText());
          assertEquals("", lastName.getText());
        });
  }
}
