import java.util.ArrayList;

public class Listadeusuarios {

    public void listaUsuarios() {
        ArrayList<String> usuarios = new ArrayList<>();

        usuarios.add("Yuri");
        usuarios.add("Vitor");
        usuarios.add("Andressa");
        usuarios.add("Luiza");

        System.out.println("Lista de usuarios:");
        System.out.println();

        for (int i = 0; i<usuarios.size();i++) {
            System.out.println((i + 1) + ": " +  usuarios.get(i));
        }
    }
}
