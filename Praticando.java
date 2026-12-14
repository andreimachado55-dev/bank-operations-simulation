import java.util.Scanner;

/*projeto: simulação de operações bancarias simples via console*/

public class Praticando{
	public static void main(String[] angs){
		
		// dados iniciais da conta
		
		String nome= "Andrei";
		String tipoDeConta= "Corrente";				
		double saldoDisponivel= 2500.00;
		int opcao = 0;

		
		Scanner leitor= new Scanner(System.in); 
		
		//Exibição do Cabeçalho
				
		System.out.println("#####################");
		System.out.println("Nome:" + nome);
		System.out.println("Tipo De Conta:" + tipoDeConta);			
		System.out.printf("Saldo Disponivel é: R$ %.2f%n" , saldoDisponivel);
		System.out.println("#####################");
		
		//Loop Principal Do Menu De Operações
		
		while(opcao != 4){
			System.out.println("\n operações");
			System.out.println("\n1- Consultar Saldo");
			System.out.println("2-receber transferência");
			System.out.println("3-transferir");
			System.out.println("4-sair");
			System.out.print("Escolha uma opção: ");
			
			
			opcao= leitor.nextInt();
			
			
			if(opcao == 1){
				System.out.printf("Saldo Disponivel é: R$ %.2f%n" , saldoDisponivel);
				
				}else if(opcao == 2){
						System.out.println("Informe o valor a receber:");
						
						double  valorRecebido= leitor.nextDouble();
						
						saldoDisponivel += valorRecebido;
						System.out.printf("Saldo Atualizado é: R$ %.2f%n", saldoDisponivel);
						
						}else if(opcao == 3){
							System.out.println("informe o valor que quer transferir:");
							
							
							double transferencia= leitor.nextDouble();
							
							if(saldoDisponivel < transferencia){
								System.out.println("valor invalido!!!");
								
								}else{
									saldoDisponivel -= transferencia;
									System.out.printf("Saldo Atualizado é: R$ %.2f%n", saldoDisponivel);
								}
								}else if(opcao != 4){
									System.out.println("numero invalido!!!");		
									
								}
						}
							System.out.println("Programa Encerrado");
							leitor.close();
					}
				}
				
						
								
							
							
							
					
							 
					
				
			
			
			
			
			
			
			
		

		
		

			
