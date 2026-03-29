public class Main {
    public static void main(String[] args) {

        Carro carro1 = new Carro();
        carro1.marca = "Volkswagen";
        carro1.modelo = "Fusca";
        carro1.ano = 1970;

        Carro carro2 = new Carro();
        carro2.marca = "Ferrari";
        carro2.modelo = "F40";
        carro2.ano = 1987;

        System.out.println("   Cadastro de Carros   ");
        System.out.println("Carro 1: " + carro1.marca + " " + carro1.modelo + " (" + carro1.ano + ")");
        System.out.println("Carro 2: " + carro2.marca + " " + carro2.modelo + " (" + carro2.ano + ")");
    }
}