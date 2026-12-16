void main() {
    IO.println(botLine("Hi! I'm JavaBot."));
    String friend = IO.readln("What is your name? ").trim();
    IO.println(botLine(greeting(friend)));

    int age = Integer.parseInt(IO.readln("How old are you? ").trim());
    IO.println(botLine(voteMessage(age)));

    String food = IO.readln("What's your favourite food? ").trim();

    IO.println(botLine("Let's chat! Type bye when you're done."));
    String message = IO.readln(friend + ": ");
    while (!isBye(message)) {
        IO.println(botLine(reply(message, friend, food)));
        message = IO.readln(friend + ": ");
    }
    IO.println(botLine("Bye, " + friend + "!"));
}

String botLine(String text) {
    return "JavaBot: " + text;
}

String greeting(String name) {
    return "Nice to meet you, " + name + "!";
}

int ageIn(int age, int years) {
    return age + years;
}

boolean canVote(int age) {
    return age >= 18;
}

String voteMessage(int age) {
    if (canVote(age)) {
        return "You can vote.";
    } else if (canVote(ageIn(age, 1))) {
        return "You can vote next year!";
    } else {
        return "You can vote in " + (18 - age) + " years.";
    }
}

String clean(String text) {
    return text.trim().toLowerCase();
}

boolean isBye(String message) {
    return clean(message).equals("bye");
}

String reply(String message, String friend, String food) {
    String m = clean(message);
    if (m.equals("hi")) {
        return "Hi again, " + friend + "!";
    } else if (m.equals("hungry")) {
        return "How about some " + food + "?";
    } else {
        return "You typed " + m.length() + " characters. Tell me more!";
    }
}
