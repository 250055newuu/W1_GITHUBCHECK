//void main(){
//
//    Scanner input = new Scanner(System.in);
//
//    System.out.println("Enter your name: ");
//    String name = input.nextLine();
//
//    System.out.println("Enter your age: ");
//    int age = input.nextInt();
//
//    input.nextLine();
//
//    System.out.printf("Whats your dream job %s%n", name + " ?");
//    String job = input.nextLine();
//
//    System.out.printf("Name: %s%nAge: %d%nDream Job: %s%n", name, age, job);
//}


//void main(){
//    System.out.println("--------------------------------");
//    System.out.printf("%27s%n", "Java's Primitive Tyres");
//    System.out.println("--------------------------------");
//    System.out.printf("%10s %8s %12s %n", "| CATEGORY", "| NAME", "| BITS |");
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.printf("%10s %10s   | %04d |%n", "| Floating", "| double", 64);
//    System.out.println("--------------------------------");
//}


//problem 5
//
//void main(){
//    Scanner input = new Scanner(System.in);
//    System.out.println("Enter the length: ");
//    double length = input.nextDouble();
//
//    System.out.println("Enter the height: ");
//    double height = input.nextDouble();
//
//    double area = ((Math.sqrt(3)/4) * (length*length));
//    double volume = (area * length);
//
//    System.out.printf(
//            "The area is: %f%nThe volume is: %f%n", area, volume
//    );
//}


//problem 6
//
void main(){
    Scanner input = new Scanner(System.in);
    System.out.println("Enter the price of your meal: ");
    double meal = input.nextDouble();

    //Taking tac rate of NYC which is almost 9%

    double tip = meal * 0.18;
    double tax = meal * 0.9;
    double total = meal + tip + tax;
    System.out.printf("The tip is: %.2f%nThe tax is: %.2f%nGrand Total: %.2f", tip, tax, total);
}