package ifpa.atividade.davi.cidade.modulos;

import ifpa.atividade.davi.cidade.abstratas.Estrutura;

public class Casa extends Estrutura {
    private String nomeProp;
    private double iptu;
    private String situacaoIptu;
    private int moradores;

    public Casa(String nome, String nomeProp, double iptu, String situacaoIptu, int moradores) {
        super(nome);
        this.nomeProp = nomeProp;
        this.iptu = iptu;
        this.situacaoIptu = situacaoIptu;
        this.moradores = moradores;
    }

    @Override
    public void funcionar() {
        System.out.println(nome + " está sendo usada como moradia.");
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Nome do proprietário: " + nomeProp);
        System.out.println("IPTU: " + iptu);
        System.out.println("Situação do IPTU: " + situacaoIptu);
        System.out.println("Moradores: " + moradores);
    }
}