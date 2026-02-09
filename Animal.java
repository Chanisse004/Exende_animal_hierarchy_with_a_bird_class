public class Animal {

    public void makeSound(){
        System.out.println("Animal makes a sound");

    }
}

class Bird extends Animal {
    public void fly(){
        System.out.println("Bird does: Flying!");
    }

    @Override

    public void makeSound(){
        System.out.println("Bird says: Chirp");
    }
}
class Dog extends Animal{

    @Override

    public void makeSound(){
        System.out.println("Dog says: Bark!");
    }
}
class Cat extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Cat says: Meow!");
    }
}
