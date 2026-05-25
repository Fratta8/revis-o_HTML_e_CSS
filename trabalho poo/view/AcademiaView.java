package view;

public class AcademiaView implements View {
    
    public void menu() {
        System.out.println("\n=== ACADEMIA MVC ===");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Agendar");
        System.out.println("3 - Pagar");
    }

    public void msg(String mensagem) {
        System.out.println(mensagem);
    }
}
