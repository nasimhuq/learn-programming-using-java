void main() {
    IO.println(greeting("Farah"));
    IO.println(greeting("Sam"));
    IO.println(canVote(25));
    IO.println(canVote(15));
}

String greeting(String name) {
    return "Nice to meet you, " + name + "!";
}

boolean canVote(int age) {
    return age >= 18;
}
