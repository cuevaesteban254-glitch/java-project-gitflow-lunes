public class Main {
    public static void main(String[] args) {
        Saludo saludo = new Saludo();
        System.out.println(saludo.generarSaludo("Listo para Produccion"));
        Despedida despedida = new Despedida(); 
        System.out.println(despedida.generarDespedida("Mundo"));
    }
}