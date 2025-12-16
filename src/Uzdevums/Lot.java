package Uzdevums;

import java.util.Random;
import java.util.Stack;
import javax.swing.JOptionPane;

public class Lot {

	public static void main(String[] args) {
			int izvele, loze;
			Stack<Integer> lozes = new Stack<>();
			Stack<Integer> laimigie = new Stack<>();
			Random rand = new Random();
			
			String[] darbibas = {"Lozēt", "Apturēt"};
			
			do {
				izvele = JOptionPane.showOptionDialog(null,"Izvēlies darbību: ", "Pokdatnis", 
						JOptionPane.DEFAULT_OPTION, 
						JOptionPane.INFORMATION_MESSAGE, null, darbibas, darbibas[0]);
				switch(izvele) {
				
				case 0:
					for(int i=0; i<11; i++) {
						loze = rand.nextInt(10);
						lozes.push(loze);
					}
					loze = 0;
					int garums = lozes.size();
					for(int i=0; i<3; i++) {
						loze += lozes.pop();
						laimigie.push(loze);
					}
					JOptionPane.showMessageDialog(null, "Laimīgās lozes: "+laimigie, "Lozes", 
							JOptionPane.INFORMATION_MESSAGE);
					break;
				
				case 1:
					JOptionPane.showMessageDialog(null, "Programma apturēta!", "Paziņojums", 
							JOptionPane.INFORMATION_MESSAGE);
					break;
				}
				
			}while(izvele != 1);
			
		}

	}
