package ifpa.atividade.davi.cidade.modulos;

import ifpa.atividade.davi.cidade.interfaces.Conectavel;

public class Ponte {
    private String nome;

    public Ponte(String nome) {
        this.nome = nome;
    }

    public void conectar(Conectavel a, Conectavel b) {
        System.out.println("A ponte " + nome + " conecta " + a.getNome() + " e " + b.getNome() + ".");
        a.receberConexao("ponte");
        b.receberConexao("ponte");
    }
}