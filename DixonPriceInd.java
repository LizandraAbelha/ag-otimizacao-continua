public class DixonPriceInd extends IndividuoContinuo {
    
    public DixonPriceInd(int d) {
        super(d, -10.0, 10.0);
    }

    public DixonPriceInd(double[] genes) {
        super(genes, -10.0, 10.0);
    }

    @Override
    public double getAvaliacao() {
        double soma = Math.pow(genes[0] - 1.0, 2);
        for (int i = 1; i < qtdGenes; i++) {
            soma += (i + 1) * Math.pow(2.0 * Math.pow(genes[i], 2) - genes[i-1], 2);
        }
        return soma;
    }

    @Override
    protected IndividuoContinuo criarInstancia(double[] genes) {
        return new DixonPriceInd(genes);
    }
}