public class ProjetoQualquer {
    public static void main(String[] args) {
        Endereco e1 = new Endereco("Rua A", 123);
        Endereco e2 = new Endereco("Rua B", 666);
        Pessoa p1 = new Pessoa("Fulano", 27, e1);
        Pessoa p2 = new Pessoa("Smara", 21, e2);

        System.out.println("[Dados da Pessoa 1]:");
        p1.mostrarDados();

        System.out.println("\n[Dados da Pessoa 2]:");
        p2.mostrarDados();
    }
}
