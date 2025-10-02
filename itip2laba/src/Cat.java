class Cat extends Animal {
    private String color;
    private static int count = 0; // счетчик объектов

    public Cat() {
        super();
        this.color = "Неизвестно";
        count++;
    }

    public Cat(String name, int age, double weight, String color) {
        super(name, age, weight);
        this.color = color;
        count++;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Мяу!");
    }

    @Override
    public void move() {
        System.out.println(name + " крадется тихо.");
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public static int getCount() { return count; }
}
