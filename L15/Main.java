public class Main{
    public static void main(String[] args){
        Animal animal=new Animal("Mickey",5);
        Dog dog=new Dog("Rex" , 3,"Golden retriever");
        Cat cat=new Cat("WHiskers",2,true);

        animal.makeSound();
        System.out.println(animal.getName()+ " is " + animal.getAge()+ " years old");
         dog.makeSound();
        System.out.println(dog.getName()+ " is " + dog.getbreed()+" and is "+ dog.getAge() + " years old");
         cat.makeSound();
        System.out.println(cat.getName()+ " is " + cat.getAge() + " years old and is "+ (cat.getisIndoor()?"indoor":"outdoor" ));

    }

}