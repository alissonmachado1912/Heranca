package exercicioHeranca;

public class Principal {
	public static void main(String[] args) {
		Atendente atendente = new Atendente("Júlia", "123.456.789-00", 2500.0, "Atendente", "Suporte", 500.0);
		Gerente gerente = new Gerente("Roberto", "987.654.321-00", 8000.0, "Gerente", "Administração","Carro, Plano de saúde", 2000.0);
		
		System.out.println("Atendente: " + atendente.getNome() + " - Ajuda de custo: " + atendente.getAjudaDeCusto()
		
				+ " - Salário: " + atendente.getSalario() + " - CPF: " + atendente.getCpf() + " - Departamento: "
				+ atendente.getDepartamento() + " - Cargo: " + atendente.getCargo());
		
		System.out.println("Gerente: " + gerente.getNome() + " - Benefícios: " + gerente.getBeneficios() + " CPF: "
				+ gerente.getCpf() + " Departamento: " + gerente.getDepartamento() + " Cargo: " + gerente.getCargo()
				+ " Salário: " + gerente.getSalario());
	}
}
