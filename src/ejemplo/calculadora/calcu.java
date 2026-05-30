package ejemplo.calculadora;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;





public class calcu {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame ventanaCalc = new JFrame();
		ventanaCalc.setTitle("Calculadora Básica");
		ventanaCalc.setSize(350, 360); 
		ventanaCalc.setLayout(null);
		ventanaCalc.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventanaCalc.setVisible(true);



		JPanel panelCalc = new JPanel();
		panelCalc.setLayout(null);
		panelCalc.setBounds(20, 20, 290, 280); 
		ventanaCalc.add(panelCalc);

        
		JLabel etiquetaNum1 = new JLabel("Número 1:");
		etiquetaNum1.setBounds(20, 20, 100, 25); 
		panelCalc.add(etiquetaNum1);
	

		JLabel etiquetaNum2 = new JLabel("Número 2:");
		etiquetaNum2.setBounds(20, 85, 100, 25); 
		panelCalc.add(etiquetaNum2);


		JTextField cajaNum1 = new JTextField();
		cajaNum1.setBounds(20, 45, 250, 30); 
		panelCalc.add(cajaNum1); 
		

		JTextField cajaNum2 = new JTextField();
		cajaNum2.setBounds(20, 110, 250, 30); 
		panelCalc.add(cajaNum2); 
		
		
		JButton botonSumar = new JButton("SUMAR");
		botonSumar.setBounds(65, 210, 160, 40);
		panelCalc.add(botonSumar);
		
		botonSumar.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	
		    	int valor1 = Integer.parseInt(cajaNum1.getText());
		    	int valor2 = Integer.parseInt(cajaNum2.getText());
		    	
		    	int sumar = valor1 + valor2;	
		    	
		    	JOptionPane.showMessageDialog(null, "el resultado de la suma es " + sumar);
		    
		    }
		
		    });
		}
	}

