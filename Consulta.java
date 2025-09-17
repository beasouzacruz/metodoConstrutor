package metodoConstrutor;

public class Consulta {

	class Data {
		private int dia;
		private int mes;
		private int ano;

		public Data() {
			this.dia = 1;
			this.mes = 1;
			this.ano = 2000;
		}

		public Data(int dia, int mes) {
			this.dia = dia;
			this.mes = mes;
			this.ano = 2000;
		}

		public Data(int dia, int mes, int ano) {
			this.dia = dia;
			this.mes = mes;
			this.ano = ano;
		}

		public String getDataFormatada() {
			return dia + "/" + mes + "/" + ano;
		}
	}

	class NomePaciente {
		private String nome;

		public NomePaciente() {
			this.nome = "Paciente Desconhecido";
		}

		public NomePaciente(String nome) {
			this.nome = nome;
		}

		public NomePaciente(String nome, String sobrenome) {
			this.nome = nome + " " + sobrenome;
		}

		public String getNome() {
			return nome;
		}
	}

	class NomeDentista {
		private String nome;

		public NomeDentista() {
			this.nome = "Dr. Desconhecido";
		}

		public NomeDentista(String nome) {
			this.nome = "Dr. " + nome;
		}

		public NomeDentista(String nome, String sobrenome) {
			this.nome = "Dr. " + nome + " " + sobrenome;
		}

		public String getNome() {
			return nome;
		}
	}
}