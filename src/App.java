public class App {
    public static void main(String[] args) throws Exception {
        long num = Long.parseLong(System.console().readLine("Por favor, introduzca un número entero positivo: "));
        long aux = num;
        long invertido = 0;
        while (aux != 0) {
            long digito = aux % 10;
            invertido = invertido * 10 + digito;
            aux /= 10;
        }
        System.out.printf("El %d%s es capicúa", num, (num == invertido) ? "" : " no");
    }
}
