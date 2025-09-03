import java.util.Scanner;

public class atv {
	public static void main(String[] args){
		int idade;
		String nome;
		String cpf;

		Scanner scanner = new Scanner(System.in);
		System.out.println("Qual sua idade: ");
		idade = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Qual seu nome?: ");
		nome = scanner.nextLine();
		System.out.println("Qual seu cpf? :");
		cpf = scanner.nextLine();
		

		scanner.close();
		System.out.println("Sua idade e " + idade +"Seu nome e: " + nome + "Seu cpf e: " +cpf);
	
	}
}
