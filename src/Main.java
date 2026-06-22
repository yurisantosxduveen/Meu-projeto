import java.util.Scanner;

public class Main {
    public void main(String[] args) {

        ServidorYuri Oliveira = new ServidorYuri();
        ServidorVitor Ugo = new ServidorVitor();
        ServidorAndressa menezes = new ServidorAndressa();
        ServidorLuiza souza = new ServidorLuiza();
        Listadeusuarios listaUsuario = new Listadeusuarios();
        Scanner scanner = new Scanner(System.in);

        String yuri = "Yuri";
        int senhaYuri = 1808;

        String vitor = "Vitor";
        int senhaVitor = 2809;

        String andressa = "Andressa";
        int senhaAndressa = 1208;

        String luiza = "Luiza";
        int senhaLuiza = 1809;

        String lista = "Lista";
        int senhaLista = 123;

        System.out.println("=== Digite o nome e a senha para acessar seu servidor! 'ou digite 'Lista' para saber os usuários cadastrados' ===");
        System.out.println();

        System.out.println("=== Digite o nome para acessar seu servidor! ===");
        String name = scanner.next();

        System.out.println();

        System.out.println("=== Digite a senha para acessar seu servidor! ===!");
        int password = scanner.nextInt();

        if (name.equals(yuri) && senhaYuri == password) {
            System.out.println("Acesso permitido!");
            Oliveira.servidorYuri();
        } else if (name.equals(vitor) && senhaVitor == password) {
            System.out.println("Acesso permitido!");
            Ugo.servidorVitor();
        } else if (name.equals(andressa) && senhaAndressa == password) {
            System.out.println("Acesso permitido!");
            menezes.servidorAndressa();
        } else if (name.equals(luiza) && senhaLuiza == password) {
            System.out.println("Acesso permitido!");
            souza.servidorLuiza();
        } else if (name.equals(lista) && senhaLista == password) {
            System.out.println("Acesso permitido!");
            listaUsuario.listaUsuarios();
        } else {
            System.out.println("Acesso negado!");
        }

    }
}