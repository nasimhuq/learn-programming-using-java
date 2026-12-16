void main() {
    String message = IO.readln("You: ");

    while (!message.equals("bye")) {
        IO.println("Bot: You said: " + message);
        message = IO.readln("You: ");
    }

    IO.println("Bot: Bye! Talk to you soon.");
}
