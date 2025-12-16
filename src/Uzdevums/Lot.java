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
			Long PLaiks = null;
			
			
			String[] darbibas = {"Lozēt", "Apskatīt lozes", "Apturēt"};
			
			do {
				izvele = JOptionPane.showOptionDialog(null,"Izvēlies darbību: ", "Pokdatnis", 
						JOptionPane.DEFAULT_OPTION, 
						JOptionPane.INFORMATION_MESSAGE, null, darbibas, darbibas[0]);
				switch(izvele) {
				
				case 0:
					if(!laimigie.isEmpty()) {
						
						Long ALaiks = System.currentTimeMillis();
						Long starpiba = ALaiks - PLaiks;
						if(starpiba  < 60000) {
							JOptionPane.showMessageDialog(null, "Izlozi var veikt pēc 1 minūtes no pēdējās izlozes!", 
									"Kļūda", JOptionPane.ERROR_MESSAGE);
							break;
						}else {
							PLaiks = System.currentTimeMillis();
							laimigie.clear();
						}
					}else {
						PLaiks = System.currentTimeMillis();
						laimigie.clear();
					}
					for(int i=0; i<11; i++) {
						loze = rand.nextInt(10);
						lozes.push(loze);
					}
					loze = 0;
					for(int i=0; i<3; i++) {
						loze += lozes.pop();
						laimigie.push(loze);
					}
					
					break;
					
				case 1:
					JOptionPane.showMessageDialog(null, "Laimīgās lozes: "+laimigie, "Lozes", 
							JOptionPane.INFORMATION_MESSAGE);
					break;
				
				case 2:
					JOptionPane.showMessageDialog(null, "Programma apturēta!", "Paziņojums", 
							JOptionPane.INFORMATION_MESSAGE);
					break;
				}
				
			}while(izvele != 2);
			
		}

	}
