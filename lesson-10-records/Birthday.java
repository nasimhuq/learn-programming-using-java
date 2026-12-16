record Friend(String name, int age, String food) {}

void main() {
    Friend farah = new Friend("Farah", 25, "biryani");
    Friend olderFarah = birthday(farah);

    IO.println(farah);
    IO.println(olderFarah);
}

Friend birthday(Friend friend) {
    return new Friend(friend.name(), friend.age() + 1, friend.food());
}
