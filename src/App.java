import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<String> nombres = new ArrayList<String>();

        for (int i = 0; i < 10; i++) {
            nombres.add(System.console().readLine("Nombres: "));
        }

        nombres.sort(null);

        System.out.println();
        System.out.println("Ordenar por Alfabético Ascendente");
        for (String string : nombres) {
            System.out.printf("%s ",string);
        }
        
        nombres.sort(Collections.reverseOrder());

        System.out.println();
        System.out.println();
        System.out.println("Ordenar por Alfabético Descendente");
        for (String string : nombres) {
            System.out.printf("%s ",string);
        }
        
    }
}
