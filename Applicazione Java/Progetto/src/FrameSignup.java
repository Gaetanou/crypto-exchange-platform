import javax.swing.*;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.awt.event.*;
import java.util.Date;

public class FrameSignup implements ActionListener {
	
	//JFrame frame;
	JPanel panel;
	JTextField textfield_cf;
	JTextField textfield_nome;
	JTextField textfield_cognome;
	JTextField textfield_tel;
	JButton button_signup;
	JButton button_back;
	JTextField textfield_email;
	JPasswordField textfield_password;
	
	public FrameSignup(JFrame frame) {	
		panel = new JPanel();		

		frame.setTitle("Crypto Exchange Sign Up");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		frame.add(panel);
		panel.setLayout(null);
		
		JLabel label_cf = new JLabel ("Codice Fiscale");
		label_cf.setBounds(105,20,180,25);
		
		textfield_cf = new JTextField();
		textfield_cf.setBounds(105,40,180,25);
		
		panel.add(label_cf);
		panel.add(textfield_cf);
		
		
		JLabel label_nome = new JLabel ("Nome");
		label_nome.setBounds(105,70,180,25);
		
		textfield_nome = new JTextField();
		textfield_nome.setBounds(105,90,180,25);
		
		panel.add(label_nome);
		panel.add(textfield_nome);
		
		
		JLabel label_cognome = new JLabel ("Cognome");
		label_cognome.setBounds(105,120,160,25);
		
		textfield_cognome = new JTextField();
		textfield_cognome.setBounds(105,140,180,25);
		
		panel.add(label_cognome);
		panel.add(textfield_cognome);
		
		JLabel label_tel = new JLabel ("Telefono");
		label_tel.setBounds(105,170,190,25);
		
		textfield_tel = new JTextField();
		textfield_tel.setBounds(105,190,180,25);
		
		panel.add(label_tel);
		panel.add(textfield_tel);
		
		JLabel label_email = new JLabel ("E-mail");
		label_email.setBounds(105,220,190,25);
		
		textfield_email = new JTextField();
		textfield_email.setBounds(105,240,180,25);
		
		panel.add(label_email);
		panel.add(textfield_email);
		
		JLabel label_password = new JLabel ("Password");
		label_password.setBounds(105,270,190,25);
		
		textfield_password = new JPasswordField();
		textfield_password.setBounds(105,290,180,25);
		
		panel.add(label_password);
		panel.add(textfield_password);
		
		button_signup = new JButton("Registrati");
		button_signup.setBounds(105,320,100,25);
		button_signup.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String cf = textfield_cf.getText();
				String nome = textfield_nome.getText(); 
				String cognome = textfield_cognome.getText();
				String tel = textfield_tel.getText(); 
				String email = textfield_email.getText();
				String password = new String(textfield_password.getPassword());
				
				ResultSet rs = null;
				PreparedStatement ps;
				try {
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_cryptoexchange","root","root");
					
					ps = con.prepareStatement("SELECT email FROM UserAccount WHERE email=?");
					ps.setString(1, email);
					rs = ps.executeQuery();
					try {
						if(rs.next()==false) {
							ps=con.prepareStatement("INSERT INTO cliente VALUES(?,?,?,?)");
			                ps.setString(1, cf);
			                ps.setString(2, nome);
			                ps.setString(3, cognome);
			                ps.setString(4, tel);
			                ps.executeUpdate();
			                try {
			                	ps=con.prepareStatement("INSERT INTO UserAccount (email, pswrd, cliente) VALUES (?,?,?)");
				                ps.setString(1, email);
				                ps.setString(2, password);
				                ps.setString(3, cf);
				                ps.executeUpdate();
				                try {
				                	long n_carta = (long)(Math.random()*10000000000000000L); //GENERAZIONE DEL NUMERO CARTA A 16 CIFRE
				                	String num_carta = String.valueOf(n_carta);
				                	ps = con.prepareStatement("SELECT id_carta FROM Carta WHERE Carta.id_carta = ?"); //CONTROLLO SE IL NUMERO DI CARTA GENERATO NON RISULTA GIÀ ESISTENTE
				                	ps.setString(1, num_carta);
				                	int mese = (int) (Math.random()*9) + 1; //GENERA MESE CASUALE PER LA DATA DI SCADENZA DELLA CARTA
				                	int anno = (int) (Math.random()*7) + 2023; //GENERA ANNO CASUALE PER LA DATA DI SCADENZA DELLA CARTA
				                	int cvv = (int) (Math.random()* ((999 - 100) + 1));
				                	
				                	String dataScadenza = anno+"-0"+mese+"-01"; //CREA LA STRINGA CON LA DATA DI SCADENZA CASUALE
				                	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd"); //CREO IL FORMATO DELLA DATA
				                	Date dataDiScadenza = formatter.parse(dataScadenza); //TRASFORMO LA STRINGA IN UNA DATA
				                	java.sql.Date data = new java.sql.Date(dataDiScadenza.getTime());
				                	//Date dataDiScadenza= formatter.format(dataScadenza);

				                	ps = con.prepareStatement("INSERT INTO Carta(id_carta, cardOwner, saldo, cashback, cvv, dataScadenza, nTransazioni) VALUES (?,?,?,?,?,?,?)");
				                	ps.setString(1, num_carta);
				                	ps.setString(2, cf);
				                	ps.setDouble(3, 0);
				                	ps.setInt(4, 2);
				                	ps.setInt(5, cvv);
				                	ps.setDate(6, data);
				                	ps.setInt(7, 0);
				                	ps.executeUpdate();
				                	try {
				                		String id = codWalletGenerator();
				                		ps = con.prepareStatement("INSERT INTO CryptoWallet(id_wallet, walletOwner) VALUES (?,?)");
					                	ps.setString(1, id);
					                	ps.setString(2, cf);
					                	ps.executeUpdate();
				                		
				                	}catch (SQLException e5) {
					                	 JOptionPane.showMessageDialog(null,"Errore nella generazione del wallet");
					                }
				                }catch (SQLException | ParseException e4) {
				                	 JOptionPane.showMessageDialog(null,"Errore nella generazione della carta");
				                }
				                JOptionPane.showMessageDialog(null,"Account creato con successo");
				                panel.setVisible(false);
				                con.close();
				                new FrameViewer(frame);
			                }catch (SQLException e3) {
			                	 JOptionPane.showMessageDialog(null,"Errore nella creazione dell'account");
			                }
						}
						else {
							JOptionPane.showMessageDialog(null,"Email esistente");
						}
					}catch (SQLException e2) {
						JOptionPane.showMessageDialog(null,"CF esistente");
					}   
	                
				}catch (SQLException e1) {
					JOptionPane.showMessageDialog(null,"Errore di connessione");
	            }
	 
			}
		});
		panel.add(button_signup);
		
		button_back = new JButton("Indietro");
		button_back.setBounds(205,320,80,25);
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
	
	public String codWalletGenerator() {
		String codWallet = new String("0x");
		String[] Caratteri = {"a", "b", "c", "d", "e", "f", "g", "h", "i",
				"l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "z", "y",
				"j", "k", "x", "w"};
		for(int i=0;i<3;i++) {
			int c = (int) (Math.random()*26);
			int n = (int) (Math.random()*10);
			codWallet += n + Caratteri[c];
		}
		return codWallet;	
	}
}
