public class RosenbrockIndFactory implements Factory {
    private int dimensao;
    public RosenbrockIndFactory(int dimensao) { this.dimensao = dimensao; }
    @Override
    public Individuo getInstance() { return new RosenbrockInd(this.dimensao); }
}