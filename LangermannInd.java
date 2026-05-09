public class LangermannInd extends IndividuoContinuo {
    
    private static final double[][] A = {
        {3.0, 5.0}, {5.0, 2.0}, {2.0, 1.0}, {1.0, 4.0}, {7.0, 9.0}
    };
    private static final double[] c = {1.0, 2.0, 5.0, 2.0, 3.0};
    private static final int m = 5;

    public LangermannInd() {
        super(2, 0.0, 10.0); 
    }

    public LangermannInd(double[] genes) {
        super(genes, 0.0, 10.0);
    }

    @Override
    public double getAvaliacao() {
        double somaOuter = 0.0;
        for (int i = 0; i < m; i++) {
            double somaInner = 0.0;
            for (int j = 0; j < 2; j++) {
                somaInner += Math.pow(genes[j] - A[i][j], 2);
            }
            double expTerm = Math.exp(-somaInner / Math.PI);
            double cosTerm = Math.cos(Math.PI * somaInner);
            somaOuter += c[i] * expTerm * cosTerm;
        }
        return somaOuter;
    }

    @Override
    protected IndividuoContinuo criarInstancia(double[] genes) {
        return new LangermannInd(genes);
    }
}