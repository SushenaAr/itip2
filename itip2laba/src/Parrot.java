class Parrot extends Animal {
    private String species;

    public Parrot() {
        super();
        this.species = "Неизвестный";
    }

    public Parrot(String name, int age, double weight, String species) {
        super(name, age, weight);
        this.species = species;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Кар-кар!");
    }

    @Override
    public void move() {
        System.out.println(name + " летает по комнате.");
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
}
