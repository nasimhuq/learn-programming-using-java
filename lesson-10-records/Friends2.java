record Friend(String name, int age, String food) {}

void main() {
    Friend farah = new Friend("Farah", 25, "biryani");
    Friend sam = new Friend("Sam", 15, "pizza");

    IO.println(farah);
    IO.println(farah.name());
    IO.println(sam.age());

    IO.println(describe(farah));
    IO.println(describe(sam));
}

String describe(Friend friend) {
    return friend.name() + " is " + friend.age() + " and loves " + friend.food() + ".";
}
