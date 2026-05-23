package ifpa.atividade.davi.cidade.app;

import ifpa.atividade.davi.cidade.modulos.*;


public class Main {
    public static void main(String[] args) {

        Casa casa = new Casa("Casa", "Carlos", 500.0, "Pago", 4);
        Escola escola = new Escola("Escola", "Marina", 320, 22, 10);
        Hospital hospital = new Hospital("Hospital", "Roberto", 18, 25, 40);

        Estrada estradaPrincipal = new Estrada("Principal");
        Estrada estradaSecundaria = new Estrada("Secundaria");

        Ponte ponte = new Ponte("Central");

        System.out.println("=== DADOS DAS ESTRUTURAS ===");
        casa.mostrar();
        System.out.println();
        escola.mostrar();
        System.out.println();
        hospital.mostrar();
        System.out.println();

        System.out.println("=== FUNCIONAMENTO ===");
        casa.funcionar();
        escola.funcionar();
        hospital.funcionar();
        System.out.println();

        System.out.println("=== CONEXÕES DA CIDADE ===");

        // Estrada principal conecta tudo
        estradaPrincipal.conectar(casa, escola);
        estradaPrincipal.conectar(escola, hospital);
        estradaPrincipal.conectar(casa, hospital);

        System.out.println();

        // Estrada secundária também conecta
        estradaSecundaria.conectar(casa, escola);
        estradaSecundaria.conectar(hospital, casa);

        System.out.println();

        // Ponte conecta pontos específicos
        ponte.conectar(escola, hospital);
    }
}