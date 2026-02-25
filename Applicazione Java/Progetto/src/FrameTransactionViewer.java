import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.*;

public class FrameTransactionViewer {
	
	JTextField textfield_dataInizio;
	JTextField textfield_dataFine;
	JButton button_conferma;
	JButton button_back;
	public FrameTransactionViewer(JFrame frame, String email) {
		JPanel panel = new JPanel();
		frame.setTitle("Movimenti");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		frame.add(panel);
		frame.setSize(900, 500);
		panel.setLayout(null);
		
		JLabel label_dataInizio = new JLabel ("Data Inizio");
		label_dataInizio.setBounds(100,10,120,25);
		
		textfield_dataInizio = new JTextField();
		textfield_dataInizio.setBounds(100,30,100,25);
		
		panel.add(label_dataInizio);
		panel.add(textfield_dataInizio);
		
		JLabel label_dataFine = new JLabel ("Data Fine");
		label_dataFine.setBounds(200,10,120,25);
		
		textfield_dataFine = new JTextField();
		textfield_dataFine.setBounds(200,30,100,25);
		
		panel.add(label_dataFine);
		panel.add(textfield_dataFine);
		
		JTextArea textArea = new JTextArea();
		textArea.setEditable(false);
		textArea.setBounds(40,70,800,370);
		panel.add(textArea);
		button_back = new JButton("Indietro");
		button_back.setBounds(400,30,100,24);
		button_back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameOperations(frame,email);
			}
		});
		panel.add(button_back);
		
		button_conferma = new JButton("Conferma");
		button_conferma.setBounds(300,30,100,24);
		button_conferma.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			Date dateInizio = Date.valueOf(textfield_dataInizio.getText());
			Date dateFine = Date.valueOf(textfield_dataFine.getText());
			try {	
				PreparedStatement ps;
				ResultSet rs;
				textArea.setText("");
				Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_cryptoexchange","root","root");
				
				ps = con.prepareStatement("SELECT TC.id_transazioneCrypto, TC.quantita, TC.prezzoAcquisto, TC.token, TC.tipo, T.dataTransazione FROM TransazioneCrypto as TC,  Transazione as T WHERE TC.id_transazioneCrypto = T.id_transazione AND T.dataTransazione BETWEEN ? AND ? AND T.transactionMaker IN "
						+ "(SELECT C.id_carta FROM Carta as C, Cliente as CL WHERE CL.cf = C.cardOwner AND CL.cf IN "
						+ "(SELECT UA.cliente FROM UserAccount as UA WHERE UA.email = ?)) ORDER BY 'T.dataTransazione' DESC;");
				ps.setDate(1, dateInizio);
				ps.setDate(2, dateFine);
				ps.setString(3, email);
				rs = ps.executeQuery();
				textArea.append("ID");
				textArea.append("\tQuantita");
				textArea.append("\t\tPrezzoAcquisto");
				textArea.append("\t\tToken");
				textArea.append("\t\tTipo");
				textArea.append("\tData\n");
				
				while(rs.next()) {
					textArea.append(""+rs.getString("TC.id_transazioneCrypto")+"");
					textArea.append("\t"+rs.getDouble("TC.quantita")+"");
					textArea.append("\t"+rs.getDouble("TC.prezzoAcquisto")+"");
					textArea.append("\t"+rs.getString("TC.token")+"               ");
					textArea.append("\t"+rs.getString("TC.tipo")+"");	
					textArea.append("\t"+rs.getString("T.dataTransazione")+"\n");	
				}	
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		});
		panel.add(button_conferma);
		

		
	
	}
}
