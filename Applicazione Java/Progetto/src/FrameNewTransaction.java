import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;  

import javax.swing.*;

public class FrameNewTransaction {
	
	JTextField textfield_id;
	JTextField textfield_importo;
	JTextField textfield_data;
	JComboBox <String> combobox_tipo;
	JButton button_back;
	JButton button_conferma;
	JPanel panel;
	public FrameNewTransaction(JFrame frame, String email) {
		panel = new JPanel();
		String[] optionsToChoose = {"Entrata", "Uscita"};
		if(frame!=null) {
			
			frame.setTitle("New Transaction");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setVisible(true);
			
			frame.add(panel);
			panel.setLayout(null);
		}
		
		JLabel label_importo = new JLabel ("Importo");
		label_importo.setBounds(105,50,180,25);
		
		textfield_importo = new JTextField();
		textfield_importo.setBounds(105,70,180,25);
		
		panel.add(label_importo);
		panel.add(textfield_importo);
		
		JLabel label_tipo = new JLabel ("Tipo Transazione");
		label_tipo.setBounds(105,100,160,25);
		
		combobox_tipo = new JComboBox<>(optionsToChoose);
		combobox_tipo.setBounds(105,120,180,25);
		//jComboBox.getItemAt(jComboBox.getSelectedIndex());
		
		panel.add(label_tipo);
		panel.add(combobox_tipo);
		
		JLabel label_data = new JLabel ("Data transazione");
		label_data.setBounds(105,150,190,25);
		
		textfield_data = new JTextField();
		textfield_data.setBounds(105,170,180,25);
		
		panel.add(label_data);
		panel.add(textfield_data);
		
		button_back = new JButton("Indietro");
		button_back.setBounds(105,230,180,25);
		button_back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameOperations(frame,email);
			}
		});
		panel.add(button_back);
		
		button_conferma = new JButton("Conferma");
		button_conferma.setBounds(105,200,180,25);
		button_conferma.addActionListener(new ActionListener() {
			@SuppressWarnings("resource")
			public void actionPerformed(ActionEvent e) {
				Double importo = Double.parseDouble(textfield_importo.getText()); 
				String tipo = (String) combobox_tipo.getSelectedItem();
				Date data = Date.valueOf(textfield_data.getText());
				insertTransaction(email,importo,tipo,data,0);
                JOptionPane.showMessageDialog(null,"Transazione inserita con successo");
                panel.setVisible(false);
				new FrameOperations(frame,email);
				
			}
		});
		panel.add(button_conferma);
	
	}
	
	@SuppressWarnings("resource")
	public String insertTransaction(String email, Double importo, String tipo, Date data, int check){

		String id = codTransactionGenerator();
		ResultSet rs = null;
		PreparedStatement ps;
		try {
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_cryptoexchange","root","root");
			ps = con.prepareStatement("SELECT C.id_carta, C.saldo, CL.cf, C.cashback, C.nTransazioni FROM Carta as C, UserAccount as UA, Cliente as CL WHERE UA.email = ? AND UA.cliente = CL.cf AND CL.cf = C.cardOwner");
			ps.setString(1, email);
			rs = ps.executeQuery();
			
			try {
				String idCarta = null;
				Double saldo = 0.0;
				String cf = null;
				int nTransazioni;
				int cashback;
				if(rs.next()) {	
					idCarta = rs.getString("C.id_carta");
					saldo = rs.getDouble("C.saldo");
					cf = rs.getString("CL.cf");
					cashback = rs.getInt("C.cashback");
					nTransazioni = rs.getInt("C.nTransazioni");
					nTransazioni++;
					try {             
		                if(tipo.equals("Entrata")) {
			                ps=con.prepareStatement("UPDATE Carta SET saldo=?, nTransazioni=? WHERE Carta.cardOwner = ?");
			                Double new_saldo = saldo + importo;
			                ps.setDouble(1, new_saldo);
			                ps.setInt(2, nTransazioni);
			                ps.setString(3, cf);
			                ps.executeUpdate();
						}else if(tipo.equals("Uscita") && importo <= saldo){
			                Double new_saldo = saldo - importo;
			                ps=con.prepareStatement("UPDATE Carta SET saldo=?, nTransazioni=? WHERE Carta.cardOwner = ?");
			                ps.setDouble(1, new_saldo);
			                ps.setInt(2, nTransazioni);
			                ps.setString(3, cf);
			                ps.executeUpdate();
			                
						}else {
							JOptionPane.showMessageDialog(null,"Saldo insufficiente ("+ saldo +")");
							throw new IllegalArgumentException("Saldo insufficiente");
							
						}
					
						ps=con.prepareStatement("INSERT INTO Transazione VALUES(?,?,?,?,?)");
		                ps.setString(1, id);
		                ps.setDouble(2, importo);
		                ps.setString(3, tipo);
		                ps.setDate(4, data);
		                ps.setString(5, idCarta);
		                ps.executeUpdate();
		                
		                if(check==0) {
			                FrameNewCryptoTransaction fnct = new FrameNewCryptoTransaction(null,email);
			                Double importoCashback = (importo/100) * cashback;
			                fnct.insertCryptoTransactionBuy(id, email, importoCashback, data, "(CRO) Crypto.com Coin", "Cashback");
		                }
		                
		                con.close();
					}catch (SQLException e1) {
						JOptionPane.showMessageDialog(null,"Saldo Insufficiente");
		            } 
				}
			}catch (SQLException e1) {
				JOptionPane.showMessageDialog(null,"Errore");
            } 
		}catch (SQLException e2) {
			JOptionPane.showMessageDialog(null,"Errore di connessione");
        }
		return id;
	}
	
	public String codTransactionGenerator() {
		String codTransazione = new String("T");
		String[] Caratteri = {"A", "B", "C", "D", "E", "F", "G", "H", "I",
				"L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "Z", "Y",
				"J", "K", "X", "W"};
		for(int i=0;i<3;i++) {
			int c = (int) (Math.random()*26);
			int n = (int) (Math.random()*10);
			codTransazione += n + Caratteri[c];
		}
		return codTransazione;	
	}
}
