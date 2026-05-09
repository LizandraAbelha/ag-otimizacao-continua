public class RosenbrockInd extends IndividuoContinuo {
    
    public RosenbrockInd(int d) {
        super(d, -5.0, 10.0); 
    }

    public RosenbrockInd(double[] genes) {
        super(genes, -5.0, 10.0);
    }

    @Override
    public double getAvaliacao() {
        double soma = 0.0;
        for (int i = 0; i < qtdGenes - 1; i++) {
            double termo1 = 100.0 * Math.pow(genes[i+1] - Math.pow(genes[i], 2), 2);
            double termo2 = Math.pow(genes[i] - 1.0, 2);
            soma += termo1 + termo2;
        }
        return soma;
    }

    @Override
    protected IndividuoContinuo criarInstancia(double[] genes) {
        return new RosenbrockInd(genes);
    }
}