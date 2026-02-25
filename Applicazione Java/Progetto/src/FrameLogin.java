import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class FrameLogin implements ActionListener {
	
	JTextField textfield_email;
	JPasswordField textfield_password;
	//JFrame frame;
	JPanel panel;
	JButton button_login;
	JButton button_back;
	
	public FrameLogin(JFrame frame) {
		
		panel = new JPanel();

		frame.setTitle("Crypto Exchange Login");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		frame.add(panel);
		panel.setLayout(null);
		
		JLabel label_email = new JLabel ("E-mail");
		label_email.setBounds(105,50,180,25);
		
		textfield_email = new JTextField();
		textfield_email.setBounds(105,70,180,25);
		
		panel.add(label_email);
		panel.add(textfield_email);
		
		
		JLabel label_password = new JLabel ("Password");
		label_password .setBounds(105,90,180,25);
		
		textfield_password  = new JPasswordField();
		textfield_password.setBounds(105,110,180,25);
		
		panel.add(label_password );
		panel.add(textfield_password);
		

		button_login = new JButton("Accedi");
		button_login.setBounds(105,140,100,25);
		button_login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String email = textfield_email.getText();
				String password = new String(textfield_password.getPassword());
				String query = "SELECT email, pswrd FROM UserAccount WHERE email=? and pswrd=? ";
				
				Connection con = null;
				PreparedStatement st = null;
				ResultSet rs = null;
				try {
					con = DBConnectionPool.getConnection();
					st = (PreparedStatement) con.prepareStatement(query);
					st.setString(1, email);
					st.setString(2, password);
					rs = st.executeQuery();
					
					if (rs.next()) {
						JOptionPane.showMessageDialog(panel, "Accesso eseguito correttamente");
						panel.setVisible(false);
						new FrameOperations(frame, email);
					}
					else {
						JOptionPane.showMessageDialog(panel, "Email o Password errata");
					}
				} catch(SQLException s) {
					JOptionPane.showMessageDialog(panel, "Errore di connessione");
				} finally {
					try {
						if(rs != null) rs.close();
						if(st != null) st.close();
						DBConnectionPool.releaseConnection(con);
					} catch(SQLException s) {
					//gestisci l'eccezione
					}
				}
			}
		});
		panel.add(button_login);
		
		button_back = new JButton("Indietro");
		button_back.setBounds(205,140,80,25);
		button_back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameViewer(frame);
			}
		});
		panel.add(button_back);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
	}
}
