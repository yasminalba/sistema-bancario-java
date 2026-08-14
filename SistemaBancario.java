import java.util.Scanner;

    public class banco {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            double deposito = 0;
            double saque = 0;
            double conta = 0;
            int opcoes = 0;
            do {
                System.out.println(" Opções do Banco: 1 ao 4 ");
                System.out.println(" 1 - Depositar");
                System.out.println(" 2 - Saque");
                System.out.println(" 3 - Saldo");
                System.out.println(" 4 - Sair ");
                System.out.print(" Digite a opção escolhida:");
                opcoes = in.nextInt();
                switch (opcoes) {
                    case 1:
                        System.out.print(" Digite o valor que você vai depositar na sua conta R$: ");
                        deposito = in.nextDouble();
                        if ( deposito > 0){
                            conta += deposito;
                            System.out.println( " Deposito realizado com sucesso ");}
                        else {
                    System.out.println(" O valor do deposito deve ser maior que R$ 0,0");}
                        break;
                    case 2:
                        System.out.print( " Digite o valor do saque R$:");
                        saque = in.nextDouble();
                        if (saque<=0){
                            System.out.println("O valor do saque deve ser maior que R$ 0,00.");
                        }
                        else if (saque > conta){
                            System.out.println( " Saldo insuficiente !!");
                        }else {
                            conta -= saque;
                            System.out.println( " Saque realizado com sucesso ");
                        }
                        break;
                    case 3:{
                        System.out.print(" Seu Saldo é: R$ " + conta + "\n");
                        }break;
                    case 4:
                        System.out.println(" Muito Obrigada por usar nosso banco digital =)");
                        break;
                    default:
                        System.out.println(" Opção Invalida!!");
                }
            } while (opcoes !=4);
            in.close();
        }

    }

