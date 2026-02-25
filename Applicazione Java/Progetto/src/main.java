import javax.swing.*;
public class main {
	public static void main(String[] args) {
		final int FRAME_WIDTH = 400;
		final int FRAME_HEIGHT = 400;
		
		JFrame frame = new JFrame();
		frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
		new FrameViewer(frame);
	}

}
