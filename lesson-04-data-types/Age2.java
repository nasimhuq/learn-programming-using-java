void main() {
    String friend = IO.readln("What is your name? ");
    int age = Integer.parseInt(IO.readln("How old are you? "));
    IO.println("Nice to meet you, " + friend + "!");
    IO.println("Next year you will be " + (age + 1));
}
