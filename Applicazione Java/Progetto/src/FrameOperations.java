import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class FrameOperations implements ActionListener {
	//static JFrame frame;
	static JButton button_Op1;
	static JButton button_Op2;
	static JButton button_Op3;
	static JButton button_Op4;	
	static JButton button_Op5;
	static JButton button_Op6;
	static JButton button_Op7;
	static JButton button_Op8;	
	static JButton button_Op9;
	static JButton button_Op10;
	static JButton button_logout;
	static JTextArea textArea;
	
	public FrameOperations(JFrame frame, String email) {
		//frame = new JFrame();
		frame.setSize(400, 400);
		
		JPanel panel = new JPanel();
		
		frame.setTitle("Your Account");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		panel.setLayout(null);
		frame.add(panel);
		
		JPanel panel2 = new JPanel();
		panel2.setLayout(null);
		
		panel2.setVisible(false);
		//frame.add(panel2);
		
		//Creare nuova transazione
		button_Op1 = new JButton("Nuova Transazione");
		button_Op1.setBounds(20,40,170,60);
		button_Op1.setFocusable(false);
		button_Op1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameNewTransaction(frame,email);
			}
		});
		panel.add(button_Op1);
		
		//Creare nuova transazione crypto
		button_Op2 = new JButton("Acquista/Vendi Crypto");
		button_Op2.setBounds(190,40,170,60);
		button_Op2.setFocusable(false);
		button_Op2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameNewCryptoTransaction(frame,email);
			}
		});
		panel.add(button_Op2);
		
		//Stampa d tutti i token
		button_Op3 = new JButton("Elenco Crypto");
		button_Op3.setBounds(20,100,170,60);
		button_Op3.setFocusable(false);
		button_Op3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameElencoToken(frame,email);
			}
		});
		panel.add(button_Op3);
		
		button_Op4 = new JButton("Transazioni");
		button_Op4.setBounds(190,100,170,60);
		button_Op4.setFocusable(false);
		button_Op4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameTransactionViewer(frame,email);
			}
		});
		panel.add(button_Op4);
		
		button_Op5 = new JButton("Carta");
		button_Op5.setBounds(20,160,170,60);
		button_Op5.setFocusable(false);
		button_Op5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				panel.setVisible(false);
				frame.add(panel2);
				panel2.setVisible(true);
				
				JTextArea textArea = new JTextArea();
				textArea.setEditable(false);
				textArea.setText("");
				textArea.setBounds(0,0,400,400);
				
				panel2.add(textArea);
				
				PreparedStatement ps;
				ResultSet rs;
				try {
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_cryptoexchange","root","root");
					ps = con.prepareStatement("SELECT id_carta , cvv, dataScadenza, cashback, saldo, nTransazioni FROM Carta, UserAccount, Cliente WHERE cardOwner = cf AND UserAccount.email = ? AND UserAccount.cliente = Cliente.cf");
					ps.setString(1, email);
					rs = ps.executeQuery();
					while(rs.next()) {
						textArea.append("\n\n\n\t N. Carta: "+rs.getString("id_carta")+"\n");
						textArea.append("\t CVV: "+rs.getInt("cvv")+"\n");
						textArea.append("\t Data di scadenza: "+rs.getDate("dataScadenza")+"\n");
						textArea.append("\t Cashback: "+rs.getInt("cashback")+"%\n");
						textArea.append("\t N. Transazioni: "+rs.getInt("nTransazioni")+"\n");	
						textArea.append("\t Saldo: "+rs.getDouble("saldo")+"\n\n");	
					}	
					con.close();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}	
			}
		});
		panel.add(button_Op5);
		
		
		JButton button_back = new JButton("Indietro");
		button_back.setBounds(175,180,80,25);
		button_back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel2.setVisible(false);
				panel.setVisible(true);
			}
		});
		panel2.add(button_back);

		JLabel label_utente = new JLabel("Utente: ");
		label_utente.setBounds(150,240,50,25);
		panel.add(label_utente);
		
		JLabel label_nome = new JLabel("");
		label_nome.setText(email);
		label_nome.setBounds(200,240,170,25);
		panel.add(label_nome);
		
		button_logout = new JButton("Logout");
		button_logout.setBounds(190,160,170,60);
		button_logout.setFocusable(false);
		button_logout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameViewer(frame);
			}
		});
		panel.add(button_logout);
		
		frame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}

}
