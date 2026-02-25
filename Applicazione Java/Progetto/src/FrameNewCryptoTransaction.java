import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.*;

public class FrameNewCryptoTransaction {
	JTextField textfield_id;
	JTextField textfield_importo;
	JTextField textfield_data;
	JComboBox <String> combobox_crypto;
	JButton button_back;
	JTextField textfield_quantita;
	JButton button_compra;
	JButton button_vendi;
	JPanel panel;
			
	public FrameNewCryptoTransaction(JFrame frame, String email) {

			panel = new JPanel();
			String[] cryptoToChoose = {"(BTC) Bitcoin", "(ETH) Ethereum", "(BNB) Binance coin", "(ADA) Cardano", "(SOL) Solana", "(XRP) Ripple", "(LUNA) Terra", "(CRO) Crypto.com Coin", "(DOGE) Dogecoin"};
			
			if(frame!=null) {
			
			frame.setTitle("New Crypto Transaction");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setVisible(true);
			
			frame.add(panel);
			
			}
			panel.setLayout(null);

			JLabel label_crypto = new JLabel ("Cryptocurrecny");
			label_crypto.setBounds(105,50,180,25);
			
			combobox_crypto = new JComboBox<>(cryptoToChoose);
			combobox_crypto.setBounds(105,70,180,25);
			
			panel.add(label_crypto);
			panel.add(combobox_crypto);
			
			JLabel label_importo = new JLabel ("Importo (€)");
			label_importo.setBounds(105,100,180,25);
			
			textfield_importo = new JTextField();
			textfield_importo.setBounds(105,120,180,25);
			
			panel.add(label_importo);
			panel.add(textfield_importo);
			
			JLabel label_data = new JLabel ("Data transazione");
			label_data.setBounds(105,150,160,25);
			
			textfield_data = new JTextField();
			textfield_data.setBounds(105,170,180,25);
			panel.add(label_data);
			panel.add(textfield_data);
			
			button_compra = new JButton("Compra");
			button_compra.setBounds(105,200,180,25);
			button_compra.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
					Double importo = Double.parseDouble(textfield_importo.getText()); 
					Date data = Date.valueOf(textfield_data.getText());
					String token = (String) combobox_crypto.getSelectedItem();
					insertCryptoTransactionBuy("",email, importo, data, token , "Acquisto");
	                JOptionPane.showMessageDialog(null,"Transazione eseguita con successo");
	                panel.setVisible(false);
					new FrameOperations(frame,email);
				}	
			});
			panel.add(button_compra);
			
			button_vendi = new JButton("Vendi");
			button_vendi.setBounds(105,230,180,25);
			button_vendi.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
					Double importo = Double.parseDouble(textfield_importo.getText()); 
					Date data = Date.valueOf(textfield_data.getText());
					String token = (String) combobox_crypto.getSelectedItem();
					insertCryptoTransactionSell(email, importo, data, token );
	                JOptionPane.showMessageDialog(null,"Transazione eseguita con successo");
	                panel.setVisible(false);
					new FrameOperations(frame,email);
				}	
			});
			panel.add(button_vendi);

			
			button_back = new JButton("Indietro");
			button_back.setBounds(105,260,180,25);
			button_back.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					panel.setVisible(false);
					new FrameOperations(frame,email);
				}
			});
			panel.add(button_back);
		}
	
	public void insertCryptoTransactionBuy(String id, String email, Double importo, Date data, String token, String tipo) {
		Double saldo = 0.0;
		Double quantita=0.0;
		String cf = null;
		Double valore = 0.0;
		long capitalizzazione;
		String idWallet = null;
		long circulationSupply;
		
		ResultSet rs = null;
		PreparedStatement ps;
		try {
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_cryptoexchange","root","root");
			ps = con.prepareStatement("SELECT C.saldo, CL.cf, W.id_wallet FROM Carta as C, UserAccount as UA, Cliente as CL, CryptoWallet as W WHERE UA.email = ? AND UA.cliente = CL.cf AND CL.cf = C.cardOwner AND W.walletOwner = CL.cf");
			ps.setString(1, email);
			rs = ps.executeQuery();
			try {
				if(rs.next()) {
					saldo = rs.getDouble("C.saldo");
					cf = rs.getString("CL.cf");
					idWallet = rs.getString("W.id_wallet");
					try {
		                if(importo <= saldo || tipo.equals("Cashback")) {	                	    
			                ps = con.prepareStatement("SELECT T.valore, T.capitalizzazione, T.circulationSupply FROM Token as T WHERE T.nome = ? ");
			                ps.setString(1, token);
							rs = ps.executeQuery();
	
							if(rs.next()) {
								
								valore = rs.getDouble("T.valore");
								capitalizzazione = rs.getLong("T.capitalizzazione");
								circulationSupply = rs.getLong("T.circulationSupply");
							
								if(!tipo.equals("Cashback")) {
									FrameNewTransaction fnt = new FrameNewTransaction(null,email);
									id = fnt.insertTransaction(email, importo, "Uscita", data, 1);
									Double new_saldo = saldo - importo;
					                updateSaldoCarta(con,new_saldo,cf);
								}
								quantita = importo/valore;
								
				                ps = con.prepareStatement("INSERT INTO TransazioneCrypto VALUES(?,?,?,?,?,?)");
				                ps.setString(1, id);
				                ps.setDouble(2, quantita);
				                ps.setDouble(3, valore);
				                ps.setString(4, token);
				                ps.setString(5, idWallet);
				                ps.setString(6, tipo);
				                ps.executeUpdate();
	 
				                capitalizzazione += importo;
				                updateToken(con,valore,capitalizzazione,circulationSupply,token);

				                con.close();
							}
		                }else {
		                	JOptionPane.showMessageDialog(null,"Saldo insufficiente ("+saldo +" Disponibile)");
							throw new IllegalArgumentException("Saldo insufficiente");
		                }
					}catch (SQLException e3) {
						JOptionPane.showMessageDialog(null,"Errore di inserimento");
					}   
	            }
			}catch (SQLException e2) {
				JOptionPane.showMessageDialog(null,"Errore di inserimento 2");
			}       
		}catch (SQLException e1) {
			JOptionPane.showMessageDialog(null,"Errore di connessione");
        }
	}	
	
	public void insertCryptoTransactionSell(String email, Double importo, Date data, String token) {
		String id;
		Double saldo = 0.0;
		Double quantita=0.0;
		String cf = null;
		Double valore = 0.0;
		long capitalizzazione;
		String idWallet = null;
		long circulationSupply;
		Double quantitaPosseduta = 0.0;
		ResultSet rs = null;
		PreparedStatement ps;
		try {
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_cryptoexchange","root","root");
			ps = con.prepareStatement("SELECT C.saldo, CL.cf, W.id_wallet FROM Carta as C, UserAccount as UA, Cliente as CL, CryptoWallet as W WHERE UA.email = ? AND UA.cliente = CL.cf AND CL.cf = C.cardOwner AND W.walletOwner = CL.cf");
			ps.setString(1, email);
			rs = ps.executeQuery();
			if(rs.next()) {
				saldo = rs.getDouble("C.saldo");
				cf = rs.getString("CL.cf");
				idWallet = rs.getString("W.id_wallet");
				try {
					ps = con.prepareStatement("SELECT T.valore, T.circulationSupply, T.capitalizzazione FROM Token as T WHERE T.nome=?");
					ps.setString(1, token);
					rs = ps.executeQuery();
					if(rs.next()) {
						valore = rs.getDouble("T.valore");
						circulationSupply = rs.getLong("T.circulationSupply");
						capitalizzazione = rs.getLong("T.capitalizzazione");;
						try {
							ps = con.prepareStatement("SELECT SUM(TC.quantita) FROM TransazioneCrypto as TC WHERE TC.wallet = ? AND TC.tipo = ? OR TC.tipo = ? AND TC.token = ?");
							ps.setString(1, idWallet);
							ps.setString(2, "Acquisto");
							ps.setString(3, "Cashback");
							ps.setString(4, token);
							rs = ps.executeQuery();
							if(rs.next())
								quantitaPosseduta = rs.getDouble("SUM(TC.quantita)");
							ps = con.prepareStatement("SELECT SUM(TC.quantita) FROM TransazioneCrypto as TC WHERE TC.wallet = ? AND TC.tipo = ? AND TC.token = ?");
							ps.setString(1, idWallet);
							ps.setString(2, "Vendita");
							ps.setString(3, token);
							if(rs.next())
								quantitaPosseduta -= rs.getDouble("SUM(TC.quantita)");
							Double TotPosseduto = quantitaPosseduta * valore;
							if(importo<=TotPosseduto) {
								FrameNewTransaction fnt = new FrameNewTransaction(null,email);
								id = fnt.insertTransaction(email, importo, "Entrata", data, 1);
								try {
									ps = con.prepareStatement("INSERT INTO TransazioneCrypto VALUES(?,?,?,?,?,?)");
					                ps.setString(1, id);
					                quantita = importo/valore;
					                ps.setDouble(2, quantita);
					                ps.setDouble(3, valore);
					                ps.setString(4, token);
					                ps.setString(5, idWallet);
					                ps.setString(6, "Vendita");
					                ps.executeUpdate();
					                
					                capitalizzazione -= importo;
					                updateToken(con,valore,capitalizzazione,circulationSupply,token);
					                
					                Double new_saldo = saldo + importo;
					                updateSaldoCarta(con,new_saldo,cf);

								}catch (SQLException e4) {
									JOptionPane.showMessageDialog(null,"Errore nell'inserimento della transazione crypto ");
						        } 	
							}
							else { 
								JOptionPane.showMessageDialog(null,"Importo superiore alla somma posseduta ( "+ TotPosseduto+ "€)");
							}
						}catch (SQLException e3) {
							JOptionPane.showMessageDialog(null,"Errore nel calcolo della somma totale di token posseduti ");
				        } 	
					}
				}catch (SQLException e2) {
					JOptionPane.showMessageDialog(null,"Errore durante il prelievo di informazioni riguardanti il token");
		        } 		
			}
		}catch (SQLException e1) {
			JOptionPane.showMessageDialog(null,"Errore di connessione");
        } 		
	}
	
	public void updateToken(Connection con, Double valore, Long capitalizzazione, Long circulationSupply, String token) {
		PreparedStatement ps;
        valore = (double) capitalizzazione/circulationSupply;
        try {
	        ps = con.prepareStatement("UPDATE Token SET capitalizzazione = ?, valore=? WHERE nome = ?");
	        ps.setLong(1, capitalizzazione);
	        ps.setDouble(2,  valore);
	        ps.setString(3, token);
	        ps.executeUpdate();
        }catch (SQLException e1) {
			JOptionPane.showMessageDialog(null,"Errore nell'aggiornare i valori del token ");
        } 	
	}
	
	public void updateSaldoCarta(Connection con, Double new_saldo, String cf) {
		PreparedStatement ps;
		try {
	        ps=con.prepareStatement("UPDATE Carta SET saldo=? WHERE Carta.cardOwner = ?");
	        ps.setDouble(1, new_saldo);
	        ps.setString(2, cf);
	        ps.executeUpdate();
		}catch (SQLException e1) {
			JOptionPane.showMessageDialog(null,"Errore nell'aggiornare il saldo della carta ");
        } 
	}
}






























