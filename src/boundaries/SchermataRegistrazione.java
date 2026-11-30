package boundaries;

import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controllers.ControllerAccesso;

import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SchermataRegistrazione extends PannelloBase {

	private static final long serialVersionUID = 1L;
	private JTextField tfUsername;
	private JPasswordField pfPassword1;
	private JPasswordField pfPassword2;
	private ControllerAccesso controllerAccesso;

	/**
	 * Create the panel.
	 */
	public SchermataRegistrazione(ControllerAccesso controllerAccesso) {
		this.controllerAccesso = controllerAccesso;
		
		setLayout(new MigLayout("", "[][grow]", "[][][][][]"));
		
		JLabel lblUsername = new JLabel("Nuovo username:");
		add(lblUsername, "cell 0 0,alignx trailing");
		
		tfUsername = new JTextField();
		add(tfUsername, "cell 1 0,growx");
		tfUsername.setColumns(10);
		
		JLabel lblPassword = new JLabel("Nuova password:");
		add(lblPassword, "cell 0 1,alignx trailing");
		
		pfPassword1 = new JPasswordField();
		add(pfPassword1, "cell 1 1,growx");
		
		JLabel lblPasswordRipeti = new JLabel("Ripetere password:");
		add(lblPasswordRipeti, "cell 0 2,alignx trailing");
		
		pfPassword2 = new JPasswordField();
		add(pfPassword2, "cell 1 2,growx");
		
		JButton btnIndietro = new JButton("Indietro");
		btnIndietro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controllerAccesso.navigaASchermataAccesso();
			}
		});
		add(btnIndietro, "flowx,cell 1 4,alignx center");
		
		JButton btnConferma = new JButton("Conferma");
		btnConferma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					controllerAccesso.registraProfilo(tfUsername.getText(), pfPassword1.getPassword(), pfPassword2.getPassword());
				}
				catch (Exception ex) {
					
				}
			}
		});
		add(btnConferma, "cell 1 4,alignx center");

	}

}
