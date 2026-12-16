void main() {
    int age = Integer.parseInt(IO.readln("How old are you? "));
    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));

    if (age >= 18 && likesCoffee) {
        IO.println("Let's grab a coffee sometime!");
    } else {
        IO.println("Let's grab a juice sometime!");
    }
}
