void main() {
    int age = 17;

    IO.println(canVote(ageIn(age, 1)));
    IO.println(botLine(greeting("Farah")));
}

int ageIn(int age, int years) {
    return age + years;
}

boolean canVote(int age) {
    return age >= 18;
}

String greeting(String name) {
    return "Nice to meet you, " + name + "!";
}

String botLine(String text) {
    return "JavaBot: " + text;
}
