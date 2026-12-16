void main() {
    int age = Integer.parseInt(IO.readln("How old are you? "));

    if (age >= 18) {
        IO.println("You are old enough to vote.");
    } else {
        IO.println("You can vote in " + (18 - age) + " years.");
    }
}
