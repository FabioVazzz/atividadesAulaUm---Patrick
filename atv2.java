import java.util.Scanner;

public class atv2 {
	public static void main(String[] args){
		int operacao;
		double n1, n2, tot = 0;

		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o primeiro numero: ");
		n1 = scanner.nextDouble();
	
		System.out.println("Digite o segundo numero: ");
		n2 = scanner.nextDouble();
		System.out.println("Qual operacao deseja realizar ? (1 para adicao)(2 para subtracao)(3 para multiplicacao)(4 para divisao) :");
		operacao = scanner.nextInt();

		if(operacao == 1){
			tot = n1 + n2;
		}
		if(operacao == 2){
			tot = n1 - n2;
		}
		if(operacao == 3){
			tot = n1 * n2;
		}
		if(operacao == 4){
			tot = n1 / n2;
		}
		scanner.close();

		System.out.println("Seu resultado e de: " + tot);
	
	}
}