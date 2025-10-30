public class Main {
    public static void main(String[] args) {
        // Criando um novo funcionário
        Funcionario funcionario1 = new Funcionario("João Silva", 3500.00, "Desenvolvedor");
        
        // Exibindo as informações do funcionário
        funcionario1.exibirInformacoes();
        
        // Modificando alguns dados
        funcionario1.setSalario(4000.00);
        funcionario1.setCargo("Desenvolvedor Sênior");
        
        System.out.println("\nApós alterações:");
        funcionario1.exibirInformacoes();
    }
}