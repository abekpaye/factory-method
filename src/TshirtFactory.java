public class TshirtFactory extends ClothFactory{
    @Override
    public Cloth createCloth() {
        return new Tshirt();
    }
}
