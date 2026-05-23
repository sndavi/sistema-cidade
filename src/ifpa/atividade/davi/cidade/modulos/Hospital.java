package ifpa.atividade.davi.cidade.modulos;

import ifpa.atividade.davi.cidade.abstratas.Estrutura;

public class Hospital extends Estrutura {
    private String nomeDirH;
    private int medicos;
    private int funcionarios;
    private int pacientes;

    public Hospital(String nome, String nomeDirH, int medicos, int funcionarios, int pacientes) {
        super(nome);
        this.nomeDirH = nomeDirH;
        this.medicos = medicos;
        this.funcionarios = funcionarios;
        this.pacientes = pacientes;
    }

    @Override
    public void funcionar() {
        System.out.println(nome + " está atendendo pacientes.");
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Nome do diretor: " + nomeDirH);
        System.out.println("Médicos: " + medicos);
        System.out.println("Funcionários: " + funcionarios);
        System.out.println("Pacientes: " + pacientes);
    }
}