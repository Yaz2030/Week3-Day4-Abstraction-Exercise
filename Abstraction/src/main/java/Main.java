public class Main {
    public static void main(String[] args){

        Book b1 = new Book("Between the fire&water", 199, "Yazeed Alhammami");
        Book b2 = new Book("Inside room", 599, "Abu Hmdan" );

        Movie m1 = new Movie("Extraction s1", 189, "joe de marly");
        Movie m2 = new Movie("Gunners", 739, "Whillihamson braham");

        System.out.println("=========PRODUCTS=========\n");

        System.out.println("\t\t\tBOOKS-");
        System.out.println("Book name: " + b1.getName());
        System.out.println("Author: " + b1.getAuthor());
        System.out.println("Price: " + b1.getPrice());
        System.out.println("After discount: " + b1.getDiscount());

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("Book name: " + b2.getName());
        System.out.println("Author: " + b2.getAuthor());
        System.out.println("Price: " + b2.getPrice());
        System.out.println("After discount: " + b2.getDiscount());

        System.out.println("\n############################\n");

        System.out.println("\t\t\tMOVIES-");

        System.out.println("Movie name: " + m1.getName());
        System.out.println("Director: " + m1.getDirector());
        System.out.println("Price: " + m1.getPrice());
        System.out.println("After discount: " + m1.getDiscount());

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("Movie name: " + m2.getName());
        System.out.println("Director: " + m2.getDirector());
        System.out.println("Price: " + m2.getPrice());
        System.out.println("After discount: " + m2.getDiscount());


    }
}
