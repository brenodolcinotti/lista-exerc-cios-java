public class App {
    public static void main(String[] args) throws Exception {
     
        Funcionario gerente = new Gerente("Breno", 10000);
        Funcionario dev = new Desenvolvedor("Beatriz", 8000);

        System.out.println("Gerente: " + gerente.getNome() + " - Bonus: R$" + gerente.calcularBonus());
        System.out.println("Desenvolvedor: " + dev.getNome() + " - Bonus: R$" + dev.calcularBonus());
    
}
    }

