void main() {
    IO.println("Hi! I'm JavaBot.");
    String friend = IO.readln("What is your name? ");

    int count = Integer.parseInt(IO.readln("How many favourite foods do you have? "));
    String[] foods = new String[count];

    for (int i = 0; i < foods.length; i++) {
        foods[i] = IO.readln("Food " + (i + 1) + "? ");
    }

    IO.println("Let me read them back:");
    for (int i = 0; i < foods.length; i++) {
        IO.println((i + 1) + ". " + foods[i]);
    }

    IO.println("Now let's chat! Type bye when you're done.");
    String message = IO.readln(friend + ": ");

    while (!message.equals("bye")) {
        if (message.equals("hi")) {
            IO.println("JavaBot: Hi again, " + friend + "!");
        } else if (message.equals("hungry")) {
            IO.println("JavaBot: How about some " + foods[0] + "?");
        } else {
            IO.println("JavaBot: Tell me more!");
        }
        message = IO.readln(friend + ": ");
    }

    IO.println("JavaBot: Bye, " + friend + "!");
}
