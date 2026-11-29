package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.println("Digete: ");
		System.out.print("Largura: ");
		int n = sc.nextInt();
		System.out.print("Altura: ");
		int c = sc.nextInt();
		int[][] matriz = new int[n][c];
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<c; j++) {
				matriz[i][j] = sc.nextInt();
			}
		}
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<c; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println("Digite um valor da matriz: ");
		int valor = sc.nextInt();
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<c; j++) {
				if(matriz[i][j] == valor) {
					System.out.println("Posicão " + i + ", " + j + ": ");
					if (j > 0) {
		                System.out.println("Esquerda: " + matriz[i][j - 1]);
		            }
		            if (i > 0) {
		                System.out.println("Acima: " + matriz[i - 1][j]);
		            }
		            if (j < n - 1) {
		                System.out.println("Direita: " + matriz[i][j + 1]);
		            }
		            if (i < c - 1) {
		                System.out.println("Abaixo: " + matriz[i + 1][j]);
		            }
				}
			}
		}
		sc.close();
		
	}
}

