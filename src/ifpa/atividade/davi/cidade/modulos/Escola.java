package ifpa.atividade.davi.cidade.modulos;

import ifpa.atividade.davi.cidade.abstratas.Estrutura;

public class Escola extends Estrutura {
    private String nomeDirE;
    private int alunos;
    private int professores;
    private int funcionarios;

    public Escola(String nome, String nomeDirE, int alunos, int professores, int funcionarios) {
        super(nome);
        this.nomeDirE = nomeDirE;
        this.alunos = alunos;
        this.professores = professores;
        this.funcionarios = funcionarios;
    }

    @Override
    public void funcionar() {
        System.out.println(nome + " está em funcionamento.");
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Nome do diretor: " + nomeDirE);
        System.out.println("Alunos: " + alunos);
        System.out.println("Professores: " + professores);
        System.out.println("Funcionários: " + funcionarios);
    }
}