class Fish extends Animal {
    private String waterType; // пресноводная или морская

    public Fish() {
        super();
        this.waterType = "Неизвестно";
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " молчит (рыбы не говорят).");
    }

    @Override
    public void move() {
        System.out.println(name + " плывёт в воде.");
    }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }
}
