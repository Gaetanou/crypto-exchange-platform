import javax.swing.*;
import java.awt.event.*;

public class FrameViewer implements ActionListener {
	
		//static JFrame frame;
		static JButton button_login;
		static JButton button_signup;
		
		public FrameViewer(JFrame frame) {
		
		final int FRAME_WIDTH = 400;
		final int FRAME_HEIGHT = 400;
		
		JPanel panel = new JPanel();
		
		frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
		frame.setTitle("Crypto Exchange");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		frame.add(panel);
		panel.setLayout(null);
		
		button_login = new JButton("Accedi");
		button_login.setBounds(115,90,150,60);
		button_login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				new FrameLogin(frame);
			}
		});
		panel.add(button_login);
		
		button_signup = new JButton("Registrati");
		button_signup.setBounds(115,155,150,60);
		button_signup.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					panel.setVisible(false);
					new FrameSignup(frame);
				}
			});
		panel.add(button_signup);
	}

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
		}
}
