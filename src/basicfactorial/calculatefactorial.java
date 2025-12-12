package basicfactorial;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class calculatefactorial extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField n;
	private JTextField factorial;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					calculatefactorial frame = new calculatefactorial();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public calculatefactorial() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel l1 = new JLabel("Calculate Factorial App");
		l1.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
		l1.setBounds(91, 10, 268, 44);
		contentPane.add(l1);
		
		JLabel number = new JLabel("Enter a Number");
		number.setFont(new Font("Tahoma", Font.PLAIN, 18));
		number.setBounds(54, 69, 133, 35);
		contentPane.add(number);
		
		n = new JTextField();
		n.setFont(new Font("Tahoma", Font.PLAIN, 18));
		n.setBounds(197, 69, 198, 35);
		contentPane.add(n);
		n.setColumns(10);
		
		JButton b1 = new JButton("factorial it");
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String num =n.getText();
				int number=Integer.parseInt(num);
				int f = 1;
				for(int i = 1; i <= number; i++) {
					f *= i;
				}
				factorial.setText("Factorial of " + number + " is " + f);
			}
		});
		b1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		b1.setBounds(174, 128, 133, 21);
		contentPane.add(b1);
		
		factorial = new JTextField();
		factorial.setFont(new Font("Tahoma", Font.PLAIN, 18));
		factorial.setBounds(71, 179, 321, 44);
		contentPane.add(factorial);
		factorial.setColumns(10);

	}
}
