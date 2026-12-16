void main() {
    double price = Double.parseDouble(IO.readln("How much is a cup of coffee? "));

    if (price < 2) {
        IO.println("That's cheap!");
    } else if (price < 5) {
        IO.println("That's a fair price.");
    } else {
        IO.println("Wow, that's expensive!");
    }
}
