package ifpa.atividade.davi.cidade.abstratas;

import ifpa.atividade.davi.cidade.interfaces.Conectavel;
import ifpa.atividade.davi.cidade.interfaces.Operavel;

public abstract class Estrutura implements Conectavel, Operavel {
    protected String nome;
    protected int conexoes;

    public Estrutura(String nome) {
        this.nome = nome;
        this.conexoes = 0;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public void receberConexao(String tipoConexao) {
        conexoes++;
        System.out.println(nome + " recebeu uma conexão por " + tipoConexao + ".");
        System.out.println("Total de conexões: " + conexoes);
    }

    public void mostrar() {
        System.out.println("Nome: " + nome);
    }
}