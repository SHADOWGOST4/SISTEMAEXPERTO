import java.util.Scanner;

public class ExpertSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿El auto arranca? (si/no): ");
        String arranca = sc.nextLine().toLowerCase();

        if (arranca.equals("no")) {
            System.out.print("¿Las luces del tablero encienden? (si/no): ");
            String luces = sc.nextLine().toLowerCase();

            if (luces.equals("no")) {
                System.out.println("Posible causa: batería descargada.");
            } else {
                System.out.println("Posible causa: fallo en el motor de arranque.");
            }

        } else {
            System.out.print("¿El auto se apaga al acelerar? (si/no): ");
            String seApaga = sc.nextLine().toLowerCase();

            if (seApaga.equals("si")) {
                System.out.println("Posible causa: problema en el suministro de combustible.");
                return;
            }

            System.out.print("¿El auto tiene humo negro? (si/no): ");
            String humoNegro = sc.nextLine().toLowerCase();
            if (humoNegro.equals("si")) {
                System.out.println("Posible causa: mezcla rica de combustible.");
                return;
            }

            System.out.print("¿El auto tiene humo blanco constante? (si/no): ");
            String humoBlanco = sc.nextLine().toLowerCase();
            if (humoBlanco.equals("si")) {
                System.out.println("Posible causa: falla en la junta de culata.");
                return;
            }

            System.out.println("No se encontró un diagnóstico con la información proporcionada.");
        }

        sc.close();
    }
}
