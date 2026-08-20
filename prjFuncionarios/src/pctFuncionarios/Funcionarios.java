package pctFuncionarios;

public class Funcionarios {
	 private String nome;
	    private int matricula;
	    private double salario;

	    public Funcionarios() {
	    }

	    public Funcionarios(String nome, int matricula, double salario) {
	        this.nome = nome;
	        this.matricula = matricula;
	        this.salario = salario;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public int getMatricula() {
	        return matricula;
	    }

	    public void setMatricula(int matricula) {
	        this.matricula = matricula;
	    }

	    public double getSalario() {
	        return salario;
	    }

	    public void setSalario(double salario) {
	        this.salario = salario;
	    }

	    public void exibirDados() {
	        System.out.println("nome: " + nome);
	        System.out.println("matricula: " + matricula);
	        System.out.println("salario: R$ " + salario);
	    }

	    public double calcularSalario() {
	        return salario;
	    }

}
