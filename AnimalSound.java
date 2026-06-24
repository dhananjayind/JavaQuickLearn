class AnimalSound {

    public void AnimalsSound(){
        System.out.println(" This is Animal Sound");
    }

    
}

class Dog extends AnimalSound{
    public void AnimalsSound(){
        System.out.println("Dog Says Bho Bho");
    }
}

class pig extends AnimalSound{
    public void AnimalsSound(){
        System.out.println(" Pag says Wee Wee");
    }
}

class Main1{
    public static void main(String[] args) {
        AnimalSound As = new AnimalSound();
        AnimalSound Dog = new Dog();
        AnimalSound pig = new pig();

        As.AnimalsSound();
        Dog.AnimalsSound();
        pig.AnimalsSound();
    }
}
