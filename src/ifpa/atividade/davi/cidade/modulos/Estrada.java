package ifpa.atividade.davi.cidade.modulos;

import ifpa.atividade.davi.cidade.interfaces.Conectavel;

public class Estrada {
    private String nome;

    public Estrada(String nome) {
        this.nome = nome;
    }

    public void conectar(Conectavel a, Conectavel b) {
        System.out.println("A estrada " + nome + " conecta " + a.getNome() + " e " + b.getNome() + ".");
        a.receberConexao("estrada");
        b.receberConexao("estrada");
    }
}