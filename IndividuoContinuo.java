import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class IndividuoContinuo implements Individuo {
    protected double[] genes;
    protected int qtdGenes;
    protected double minBound;
    protected double maxBound;
    protected Random gerador = new Random();
    
    protected double txMutacao = 0.1; 

    public IndividuoContinuo(int qtdGenes, double minBound, double maxBound) {
        this.qtdGenes = qtdGenes;
        this.minBound = minBound;
        this.maxBound = maxBound;
        this.genes = new double[qtdGenes];
        for (int i = 0; i < qtdGenes; i++) {
            this.genes[i] = minBound + (maxBound - minBound) * gerador.nextDouble();
        }
    }

    public IndividuoContinuo(double[] genes, double minBound, double maxBound) {
        this.qtdGenes = genes.length;
        this.minBound = minBound;
        this.maxBound = maxBound;
        this.genes = genes.clone();
    }

    @Override
    public boolean isMaximizacao() {
        return false; 
    }

    @Override
    public List<Individuo> recombinar(Individuo pai2) {
        IndividuoContinuo p2 = (IndividuoContinuo) pai2;
        double[] filho1 = new double[qtdGenes];
        double[] filho2 = new double[qtdGenes];


        if (gerador.nextBoolean()) {
            double beta = gerador.nextDouble();
            for (int i = 0; i < qtdGenes; i++) {
                filho1[i] = beta * this.genes[i] + (1 - beta) * p2.genes[i];
                filho2[i] = (1 - beta) * this.genes[i] + beta * p2.genes[i];
            }
        } else {
            double alpha = 0.5;
            for (int i = 0; i < qtdGenes; i++) {
                double max = Math.max(this.genes[i], p2.genes[i]);
                double min = Math.min(this.genes[i], p2.genes[i]);
                double I = max - min;
                
                double lower = min - alpha * I;
                double upper = max + alpha * I;

                filho1[i] = lower + (upper - lower) * gerador.nextDouble();
                filho2[i] = lower + (upper - lower) * gerador.nextDouble();
            }
        }

        restaurarLimites(filho1);
        restaurarLimites(filho2);

        List<Individuo> filhos = new ArrayList<>();
        filhos.add(criarInstancia(filho1));
        filhos.add(criarInstancia(filho2));
        return filhos;
    }

    @Override
    public Individuo mutar() {
        double[] mutante = this.genes.clone();

        double sigma = (maxBound - minBound) * 0.1; 
        
        for (int i = 0; i < qtdGenes; i++) {
            if (gerador.nextDouble() <= txMutacao) {
                mutante[i] += gerador.nextGaussian() * sigma;
            }
        }
        restaurarLimites(mutante);
        return criarInstancia(mutante);
    }

    private void restaurarLimites(double[] g) {
        for (int i = 0; i < g.length; i++) {
            if (g[i] < minBound) g[i] = minBound;
            if (g[i] > maxBound) g[i] = maxBound;
        }
    }

    protected abstract IndividuoContinuo criarInstancia(double[] genes);

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < qtdGenes; i++) {
            sb.append(String.format("%.4f", genes[i]));
            if (i < qtdGenes - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}