import java.util.Scanner;
public class App {
    public static void main(String[] args){
    SensorPaciente paciente1 = new SensorPaciente();

      Scanner leitor = new Scanner(System.in);
      int opcao;
      do { 
          System.out.println("---------------------------------------------------");
          System.out.println("ESCOLHA A AÇAO");
          System.out.println("---------------------------------------------------");
          System.out.println("1 - registrar id do paciente");
          System.out.println("2 - registrar temperatura");
          System.out.println("3 - registrar batimentos");
          System.out.println("4 - Gerar Relatório do paciente");
          System.out.println("0 - sair");
          System.out.println("---------------------------------------------------");
         opcao = leitor.nextInt();   
         switch (opcao) {

          case 1:
                System.out.println("Digite o id do paciente");
                paciente1.setidpaciente(leitor.nextInt());
            break; 

          case 2:
                System.out.println("Digite a temperatura do paciente");
                double temperatura = leitor.nextDouble();
                paciente1.settemperatura(temperatura);
            break;

          case 3:
                System.out.println("Digite os batimentos do paciente");
                int batimentos = leitor.nextInt();
                  paciente1.setbatimentos(batimentos);
            break;
          case 4:
                paciente1.gerarRelatorio();
            break;
          case 0:
                System.out.println("Saindo...");
            break;
         
          default:

              System.out.println("Opção inválida, tente novamente.");
            break;
         }
       } while (opcao!=0);

      }
    }
  



