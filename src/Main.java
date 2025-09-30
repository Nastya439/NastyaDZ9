public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.catchMouse();
        cat.giveVoice();

        Dog dog = new Dog();
        dog.bringStick();
        dog.play();

        Hamster hamster = new Hamster();
        hamster.hideFood();
        hamster.sleep();

        Fish fish = new Fish();
        fish.sleep();

        Spider spider = new Spider();
        System.out.println("У паука " + spider.getPawsCount() + " лапок.");
    }
}

abstract class Pet {
    private String voice;
    private int pawsCount;
    public Pet(String voice, int pawsCount){
        this.voice = voice;
        this.pawsCount = pawsCount;
    }

    public void sleep() {
        System.out.println("Сплю");
    }

    public void play() {
        System.out.println("Играю");
    }

    public void giveVoice(){
        System.out.println(voice);
    }

    public int getPawsCount(){
        return pawsCount;
    }
}

class Cat extends Pet{
    protected Cat(){
        super("мяукает", 4);
    }

    public void catchMouse(){
        System.out.println("Поймала мышку!");
    }
}

class Dog extends Pet{
    protected Dog(){
        super("гавкает", 4);
    }

    public void bringStick(){
        System.out.println("Принёс палочку, как хороший мальчик!");
    }
}

class Fish extends Pet{
    protected Fish(){
        super("..", 0);
    }
}

class Hamster extends Pet{
    protected Hamster(){
        super("хрумкает", 4);
    }

    public void hideFood(){
        System.out.println("Вся еда — в щёчках!");
    }
}

class Spider extends Pet{
    protected Spider(){
        super("..", 8);
    }
}