public class Main {
    public static void main(String[] args) {
        int n = 20;
        int elite = 4;
        int nGer = 2000;
        
        int dimensaoTeste = 10; 
 
        System.out.println("=== OTIMIZACAO CONTINUA: 32 - ROSENBROCK ===");
        Factory fRosenbrock = new RosenbrockIndFactory(dimensaoTeste);
        new Ag().executar(fRosenbrock, n, elite, nGer);

        System.out.println("\n=== OTIMIZACAO CONTINUA: 31 - DIXON-PRICE ===");
        Factory fDixon = new DixonPriceIndFactory(dimensaoTeste);
        new Ag().executar(fDixon, n, elite, nGer);

        System.out.println("\n=== OTIMIZACAO CONTINUA: 9 - LANGERMANN ===");
        Factory fLangermann = new LangermannIndFactory(); 
        new Ag().executar(fLangermann, n, elite, nGer);
    }
}