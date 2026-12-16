void main() {
    String[] friends = new String[3];
    friends[0] = IO.readln("Friend 1? ");
    friends[1] = IO.readln("Friend 2? ");
    friends[2] = IO.readln("Friend 3? ");

    IO.println("Hello " + friends[0] + "!");
    IO.println("Hello " + friends[1] + "!");
    IO.println("Hello " + friends[2] + "!");
}
