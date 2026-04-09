package abstractPrograms;

abstract class Animal // Abstract class
{
	  abstract void makeSound();//Abstract method

	  public void eat() //concrete method
	  {
	    System.out.println("I can eat.");
	  }
	}

	class Dog extends Animal  //Concrete Class
	{

	  // provide implementation of abstract method
	  public void makeSound()  //concrete method
	  {
	    System.out.println("Bark bark");
	  }
	}

public class MainClass ////Concrete Class
{

	public static void main(String[] args) {
		
		// create an object of Dog class
	    Dog d1 = new Dog();

	    d1.makeSound();
	    d1.eat();	
	}

}
