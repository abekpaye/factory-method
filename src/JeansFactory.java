public class JeansFactory extends ClothFactory{
    @Override
    public Cloth createCloth() {
        return new Jeans();
    }
}
