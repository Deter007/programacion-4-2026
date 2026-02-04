package trabajo1;

import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.JFrame;

public class Ventana extends JFrame{
	public Ventana() {
		setSize(500,500);

	
		setLocation(600,400);
		//setBounds(100,100,500,500);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false);
		setTitle("que miras");
		setLocationRelativeTo(null);
		Toolkit tk =Toolkit.getDefaultToolkit();
		Image MyIcon = tk.getImage("src\\img\\Top_icon.png");
		pantallas panelito = new pantallas();
		add(panelito);
		setVisible(true);
	}
}