public class DixonPriceIndFactory implements Factory {
    private int dimensao;
    public DixonPriceIndFactory(int dimensao) { this.dimensao = dimensao; }
    @Override
    public Individuo getInstance() { return new DixonPriceInd(this.dimensao); }
}