import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class FrameElencoToken {
	public FrameElencoToken(JFrame frame, String email) {
		frame.setSize(400, 790);
		JPanel panel = new JPanel();
		frame.setTitle("Elenco Crypto");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		frame.add(panel);
		
		panel.setLayout(null);
		
		PreparedStatement ps;
		ResultSet rs;
		
		
		
		JButton button_back = new JButton("Indietro");
		button_back.setBounds(150,720,80,25);
		button_back.setFocusable(false);
		button_back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameOperations(frame,email);
			}
		});
		panel.add(button_back);
		
		try {
			JTextArea textArea = new JTextArea();
			textArea.setEditable(false);
			textArea.setText("");
			textArea.setBounds(0,0,400,750);
			panel.add(textArea);
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_cryptoexchange","root","root");
			ps = con.prepareStatement("SELECT T.nome, T.valore, T.circulationSupply, T.capitalizzazione FROM Token as T ORDER BY T.capitalizzazione DESC");
			rs = ps.executeQuery();
			while(rs.next()) {
				textArea.append("\t"+rs.getString("T.nome")+"\n");
				textArea.append("\tValore: "+rs.getDouble("T.valore")+"\n");
				textArea.append("\tCirculation Supply: "+rs.getLong("T.circulationSupply")+"\n");
				textArea.append("\tCapitalizzazione: "+rs.getLong("T.capitalizzazione")+"\n\n");	
			}	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

		
		
	}
}
