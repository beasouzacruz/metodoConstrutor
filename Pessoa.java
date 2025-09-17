package metodoConstrutor;

public class Pessoa {
	private String nome;
	private int idade;

	// Construtor padrão
	public Pessoa() {
	}

	// Construtor com nome e idade
	public Pessoa(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}

	// Construtor com apenas nome
	public Pessoa(String nome) {
		this.nome = nome;
	}

	// Construtor com apenas idade
	public Pessoa(int idade) {
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}
}
