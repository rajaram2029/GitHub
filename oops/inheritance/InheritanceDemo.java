package oops.inheritance;

public class InheritanceDemo extends Dog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal dog = new Dog();
        dog.setId(123); // inherited from super class
        dog.sound(); // overrided behavior of sub class
    }
}
