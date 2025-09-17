package metodoConstrutor;

public class ConstrutorConsulta {

	public static void main(String[] args) {

			Data data1 = new Data();
			Data data2 = new Data(15, 9);
			Data data3 = new Data(17, 9, 2025);

			System.out.println("Datas:");
			System.out.println(data1.getDataFormatada());
			System.out.println(data2.getDataFormatada());
			System.out.println(data3.getDataFormatada());

			NomePaciente paciente1 = new NomePaciente();
			NomePaciente paciente2 = new NomePaciente("Beatriz");
			NomePaciente paciente3 = new NomePaciente("Beatriz", "Souza");

			System.out.println("NomePacientes:");
			System.out.println(paciente1.getNome());
			System.out.println(paciente2.getNome());
			System.out.println(paciente3.getNome());

			NomeDentista dentista1 = new NomeDentista();
			NomeDentista dentista2 = new NomeDentista("Carlos");
			NomeDentista dentista3 = new NomeDentista("Carlos", "Silva");

			System.out.println("NomeDentistas:");
			System.out.println(dentista1.getNome());
			System.out.println(dentista2.getNome());
			System.out.println(dentista3.getNome());
		}
	}}

}
