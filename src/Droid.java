public class Droid {
    public String name;
    private int health;
    private final int damage;

    public Droid(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
    }

    public void attack(Droid enemy) {
        enemy.health -= this.damage;
        if (enemy.health < 0) {
            enemy.health = 0;
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public Droid copy() {
        return new Droid(this.name, this.health, this.damage);
    }

    @Override
    public String toString() {
        // Виводить ім'я, тип та поточне здоров'я
        return name + " (Базовий, HP: " + health + ", Урон: " + damage + ")";
    }
}