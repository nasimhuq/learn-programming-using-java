record Friend(String name, int age, String food) {

    boolean canVote() {
        return age >= 18;
    }

    String describe() {
        return name + " is " + age + " and loves " + food + ".";
    }

    Friend birthday() {
        return new Friend(name, age + 1, food);
    }
}

void main() {
    Friend sam = new Friend("Sam", 17, "pizza");

    IO.println(sam.describe());
    IO.println(sam.canVote());

    Friend olderSam = sam.birthday();
    IO.println(olderSam.describe());
    IO.println(olderSam.canVote());
}
