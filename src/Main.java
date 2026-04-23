import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        CadastroVeiculos veiculo = new CadastroVeiculos();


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

        System.out.println("Cadastro realizado ");
        System.out.println("Nome: "+veiculo.getNome());
        System.out.println("Marca: "+veiculo.getMarca());
        System.out.println("Modelo: "+veiculo.getModelo());
        System.out.println("Id do Carro: "+veiculo.getCarID());

    }

}