import java.time.LocalDate;

public class carro {

    String modelo;
    int ano;
    String cor;

    public void exibirFichaTecnica(){
        System.out.println("Ficha Tecnica do Carro");
        System.out.println("Modelo do Carro: " + modelo);
        System.out.println("Ano de Fabricação: " + ano);
        System.out.println("Cor do Carro: " + cor);
    }

    public int calcularIdade(){

        int anoAtual = LocalDate.now().getYear();
        return anoAtual;
    }

    public static void main(String[] args){

        carro meucarro = new carro();

        meucarro.modelo = "Gol";
        meucarro.ano = 2020;
        meucarro.cor = "Vermelho";

        meucarro.exibirFichaTecnica();

        int idade = meucarro.calcularIdade();
        System.out.println("\nIdade do carro: " + idade + "ano.");
    }

}
