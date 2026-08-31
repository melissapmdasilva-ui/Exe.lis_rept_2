package lista.exer_while2; 

import javax.swing.JOptionPane;

public class ativ2_while {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	    int n1; int n2;
	    
	     n1=Integer.parseInt(JOptionPane.showInputDialog("Insira um número: "));
	     
	     n2=Integer.parseInt(JOptionPane.showInputDialog("Insira outro número: "));
	    
	    while (n1%2==0) {
	    	
			for (int contador=n1+1; contador <=n2; contador+=2) {
				
				n1=1*contador;
				JOptionPane.showMessageDialog(null, n1);
			}
	    }
			
		for (int contador=n1; contador <=n2; contador+=2) {
			
			n1=1*contador;
			JOptionPane.showMessageDialog(null, n1);
		}


			
		
	}

}
