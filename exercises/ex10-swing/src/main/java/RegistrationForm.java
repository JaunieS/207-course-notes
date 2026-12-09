import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. Right now every component is
 * crammed into a single row. Rearrange the components in {@link #buildForm()} —
 * using nested panels and layout managers (see 4.2) — so the window matches the
 * target screenshot in the notes: the two labelled text fields stacked
 * vertically, with the "Submit" and "Cancel" buttons centred in a row beneath
 * them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel fields = new JPanel(new GridBagLayout());
    GridBagConstraints cell = new GridBagConstraints();
    cell.insets = new Insets(2, 4, 2, 4);
    cell.anchor = GridBagConstraints.LINE_START;

    JTextField firstName = new JTextField(12);
    JLabel firstNameLabel = new JLabel("First name:");
    firstNameLabel.setLabelFor(firstName);
    cell.gridx = 0;
    cell.gridy = 0;
    fields.add(firstNameLabel, cell);
    cell.gridx = 1;
    fields.add(firstName, cell);

    JTextField lastName = new JTextField(12);
    JLabel lastNameLabel = new JLabel("Last name:");
    lastNameLabel.setLabelFor(lastName);
    cell.gridx = 0;
    cell.gridy = 1;
    fields.add(lastNameLabel, cell);
    cell.gridx = 1;
    fields.add(lastName, cell);

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 2));
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
    panel.add(fields, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.PAGE_END);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
