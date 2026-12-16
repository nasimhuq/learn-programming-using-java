void main() {
    IO.println("Hi! I'm FoodBot.");
    String friend = IO.readln("What is your name? ");
    IO.println("Nice to meet you, " + friend + "! Tell me your 3 favourite foods.");

    String[] foods = new String[3];
    foods[0] = IO.readln("Number 1? ");
    foods[1] = IO.readln("Number 2? ");
    foods[2] = IO.readln("Number 3? ");

    IO.println("Yum! " + foods[0] + " is your top favourite.");
    IO.println("I'd love to try " + foods[1] + " and " + foods[2] + " too.");
    IO.println("I've saved all " + foods.length + " of them. Bye, " + friend + "!");
}
