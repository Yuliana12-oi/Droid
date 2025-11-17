public class Tank extends Droid {
    private static final int BASE_HEALTH = 150;
    private static final int BASE_DAMAGE = 10;

    public Tank(String name) {
        super(name, BASE_HEALTH, BASE_DAMAGE);
    }

    @Override
    public Droid copy() {
        return new Tank(this.name);
    }
    @Override
    public String toString() {
        return super.toString().replace("Базовий", "Танк");
    }
}
