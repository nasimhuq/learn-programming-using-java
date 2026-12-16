record Friend(String name, int age, String food) {

    boolean canVote() {
        return age >= 18;
    }

    String greeting() {
        return "Nice to meet you, " + name + "!";
    }

    String voteMessage() {
        if (canVote()) {
            return name + " can vote.";
        } else {
            return name + " can vote in " + (18 - age) + " years.";
        }
    }

    String foodIdea() {
        return "How about some " + food + ", " + name + "?";
    }
}

void main() {
    IO.println(botLine("Hi! I'm JavaBot."));
    int count = Integer.parseInt(IO.readln("How many friends are here? ").trim());
    Friend[] friends = new Friend[count];

    for (int i = 0; i < friends.length; i++) {
        friends[i] = askFriend(i + 1);
        IO.println(botLine(friends[i].greeting()));
    }

    IO.println(botLine("Here's what I remember:"));
    for (int i = 0; i < friends.length; i++) {
        IO.println(botLine(friends[i].voteMessage()));
        IO.println(botLine(friends[i].foodIdea()));
    }
}

Friend askFriend(int number) {
    String name = IO.readln("Friend " + number + ", what is your name? ").trim();
    int age = Integer.parseInt(IO.readln("How old are you? ").trim());
    String food = IO.readln("Favourite food? ").trim();
    return new Friend(name, age, food);
}

String botLine(String text) {
    return "JavaBot: " + text;
}
