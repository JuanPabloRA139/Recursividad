public class App {
    static int suma(int n) {
        int resultado;
        if (n == 0) {
            resultado = 0;
        } else {
            resultado = n + suma(n - 1);
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(suma(12));
    }
}
