String friend;
String[] foods;

void main() {
    welcome();
    askFoods();
    readBackFoods();
    chat();
}

void botSays(String text) {
    IO.println("JavaBot: " + text);
}

void printFood(int number, String food) {
    IO.println(number + ". " + food);
}

void welcome() {
    botSays("Hi! I'm JavaBot.");
    friend = IO.readln("What is your name? ");
}

void askFoods() {
    int count = Integer.parseInt(IO.readln("How many favourite foods do you have? "));
    foods = new String[count];
    for (int i = 0; i < foods.length; i++) {
        foods[i] = IO.readln("Food " + (i + 1) + "? ");
    }
}

void readBackFoods() {
    botSays("Let me read them back:");
    for (int i = 0; i < foods.length; i++) {
        printFood(i + 1, foods[i]);
    }
}

void chat() {
    botSays("Now let's chat! Type bye when you're done.");
    String message = IO.readln(friend + ": ");
    while (!message.equals("bye")) {
        if (message.equals("hi")) {
            botSays("Hi again, " + friend + "!");
        } else if (message.equals("hungry")) {
            botSays("How about some " + foods[0] + "?");
        } else {
            botSays("Tell me more!");
        }
        message = IO.readln(friend + ": ");
    }
    botSays("Bye, " + friend + "!");
}
