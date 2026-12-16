void main() {
    IO.println("Hi! I'm JavaBot.");
    String friend = IO.readln("What is your name? ");
    IO.println("Nice to meet you, " + friend + "!");

    int age = Integer.parseInt(IO.readln("How old are you? "));
    if (age >= 18) {
        IO.println("You are old enough to vote.");
    } else {
        IO.println("You can vote in " + (18 - age) + " years.");
    }

    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));
    if (likesCoffee) {
        IO.println("Me too!");
        double price = Double.parseDouble(IO.readln("How much is a cup where you live? "));
        if (price < 2) {
            IO.println("That's cheap!");
        } else if (price < 5) {
            IO.println("That's a fair price.");
        } else {
            IO.println("Wow, that's expensive!");
        }
    } else {
        IO.println("No problem. Tea is nice too.");
    }

    if (age >= 18 && likesCoffee) {
        IO.println("Let's grab a coffee sometime, " + friend + "!");
    } else {
        IO.println("Let's grab a juice sometime, " + friend + "!");
    }
}
