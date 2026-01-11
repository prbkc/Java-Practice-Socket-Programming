package practice.SocketProgramming;

import javax.swing.*;
import java.awt.*;

public class SwingCalculator {
	public static void main(String[] args)
	{
		MyFrame frame = new MyFrame();
	}
	

}

class MyFrame extends JFrame
{
	MyFrame()
	{
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(400,500);
		
		
		JPanel panel = new JPanel();
		panel.setPreferredSize(new Dimension(400, 100));
		JPanel panel2 = new JPanel();
		panel2.setPreferredSize(new Dimension(400, 400));
		panel2.setLayout(new GridLayout(4, 4));
		
		
		
		
		JButton b1 = new JButton("7");
		JButton b2 = new JButton("8");
		JButton b3 = new JButton("9");
		JButton b4 = new JButton("/");
		JButton b5 = new JButton("4");
		JButton b6 = new JButton("5");
		JButton b7 = new JButton("6");
		JButton b8 = new JButton("X");
		JButton b9 = new JButton("1");
		JButton b10 = new JButton("2");
		JButton b11 = new JButton("3");
		JButton b12 = new JButton("-");
		JButton b13 = new JButton("0");
		JButton b14 = new JButton(".");
		JButton b15 = new JButton("=");
		JButton b16 = new JButton("+");
		
		JTextField display = new JTextField();
		display.setPreferredSize(new Dimension(400, 100));
		display.setFont(new Font("Consolas", Font.BOLD, 35));
		display.setForeground(Color.green);
		display.setBackground(Color.black);
		display.setEditable(false);
		panel.add(display);
		
		
		panel2.add(b1);
		panel2.add(b2);
		panel2.add(b3);
		panel2.add(b4);
		panel2.add(b5);
		panel2.add(b6);
		panel2.add(b7);
		panel2.add(b8);
		panel2.add(b9);
		panel2.add(b10);
		panel2.add(b11);
		panel2.add(b12);
		panel2.add(b13);
		panel2.add(b14);
		panel2.add(b15);
		panel2.add(b16);
		
		
		this.add(panel, BorderLayout.NORTH);
		this.add(panel2);
		this.setVisible(true);
		
		
		
		
		
	}
}
