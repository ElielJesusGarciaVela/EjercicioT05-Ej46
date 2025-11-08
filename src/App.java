public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        int altura = 0;
        int anchura = 0;
        while (!correcto) {
            try {
                altura = Integer.parseInt(System.console().readLine(
                        "Por favor, introduzca la altura del rectángulo (como mínimo 2): "));
                correcto = (altura >= 2) ? true : false;
                if (!correcto)
                    System.out.println("Introduzca un número entero positivo mayor o igual a 2.");
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        correcto = false;
        while (!correcto) {
            try {
                anchura = Integer.parseInt(System.console().readLine(
                        "Por favor, introduzca un la anchura del rectángulo (como mínimo 2): "));
                correcto = (anchura >= 2) ? true : false;
                if (!correcto)
                    System.out.println("Introduzca un número entero positivo mayor o igual a 2.");
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }

        // Variables

        int fila = 1;
        String relleno = "";
        while (fila <= altura) {
            System.out.print("*");
            for (int i = 0; i < anchura-2; i++) {
                relleno = (fila > 1 && fila < altura) ? "  " : " *";
                System.out.print(relleno);
            }
            System.out.println(" *");
            fila++;
        }
    }
}
