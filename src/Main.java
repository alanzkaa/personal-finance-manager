public class Main {
    public static void main(String[] args) {
        Transacao salario = new Transacao("Salário", 3000.00);
        Transacao mercado = new Transacao("Mercado", 450.50);

        System.out.println(salario.getDescricao() + ": " + salario.getValor());
        System.out.println(mercado.getDescricao() + ": " + mercado.getValor());
    }
}