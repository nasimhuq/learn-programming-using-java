void main() {
    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));

    if (likesCoffee) {
        IO.println("Me too! Coffee is the best.");
    } else {
        IO.println("No problem. How about a cup of tea?");
    }
}
