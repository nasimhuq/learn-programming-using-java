void main() {
    IO.println("Hi! I'm JavaBot.");

    String friend = IO.readln("What is your name? ");
    IO.println("Nice to meet you, " + friend + "!");

    int age = Integer.parseInt(IO.readln("How old are you? "));
    IO.println("Next year you will be " + (age + 1) + ".");

    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));
    IO.println("You like coffee: " + likesCoffee);

    double price = Double.parseDouble(IO.readln("How much is a cup of coffee where you live? "));
    IO.println("So two cups cost " + (price * 2) + ".");

    IO.println("Bye, " + friend + "! Talk to you soon.");
}
