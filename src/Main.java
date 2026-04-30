import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner entrada = new Scanner(System.in);
        CadastroVeiculos veiculo = new CadastroVeiculos();
        VeiculoDeLuxo luxo = new VeiculoDeLuxo();
        VeiculoPopular popular = new VeiculoPopular();
        VeiculoUtilitario utilitario = new VeiculoUtilitario();

        System.out.println("Escolha uma das opções: ");
        System.out.println("1 para Cadastrar Cliente");
        System.out.println("2 para Cadastra veiculo ");
        System.out.println("3 para Consultar estoque");
        System.out.println("4 para Consultar Situação de um veículo");
        int opcao = entrada.nextInt();
        entrada.nextLine();

        switch (opcao){
            case 1:
                break;
            case 2:
                System.out.println("Cadastrar Veiculos: ");
                System.out.println("Nome: ");
                String nomeCar = entrada.nextLine();
                veiculo.setNome(nomeCar);
                System.out.println("Marca: ");
                veiculo.setMarca(entrada.nextLine());
                System.out.println("Modelo: ");
                veiculo.setModelo(entrada.nextLine());
                System.out.println("Id do carro: ");
                veiculo.setCarID(entrada.nextLine());

                System.out.println("Escolha um veículo ");
                System.out.println("1 Veículo de luxo");
                System.out.println("2 Veículo popular");
                System.out.println("3 Veículo Utilitario ");
                System.out.println("4 Veículo médio");
                int tipo = entrada.nextInt();
                entrada.nextLine();

                switch (tipo){
                    case 1:
                        System.out.println("Quantos lugares? ");
                        luxo.setQtdLugares(entrada.nextInt());
                        entrada.nextLine();
                        System.out.println("Esse carro é esportivo? ");
                        luxo.setEsportivo(entrada.nextBoolean());
                        entrada.nextLine();
                        System.out.println("Com motorista? ");
                        luxo.setMotorista(entrada.nextBoolean());
                        entrada.nextLine();

                        break;
                    case 2:
                        System.out.println("Tem hidraulica: ");

                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    default:
                }
                break;
            case 3:

                break;
            case 4:
                break;
            default:
        }



        System.out.println("Cadastro realizado ");
        System.out.println("Nome: "+veiculo.getNome());
        System.out.println("Marca: "+veiculo.getMarca());
        System.out.println("Modelo: "+veiculo.getModelo());
        System.out.println("Id do Carro: "+veiculo.getCarID());
        System.out.println("Veiculo de Luxo! ");
        System.out.println("Quantidade de lugares "+luxo.getQtdLugares());
        System.out.println("Esportivo?"+luxo.isEsportivo());
        System.out.println("Com motorista? "+luxo.isMotorista());

    }

}