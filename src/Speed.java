public class Speed extends Droid {
    private static final int BASE_HEALTH = 80;
    private static final int BASE_DAMAGE = 30;

    public Speed(String name) {
        super(name, BASE_HEALTH, BASE_DAMAGE);
    }

    @Override
    public Droid copy() {
        return new Speed(this.name);
    }

    @Override
    public String toString() {
        return super.toString().replace("Базовий", "Швидкісний");
    }
}