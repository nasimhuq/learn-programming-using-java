void main() {
    String[] foods = new String[3];

    for (int i = 0; i < foods.length; i++) {
        foods[i] = IO.readln("Number " + (i + 1) + "? ");
    }

    for (int i = 0; i < foods.length; i++) {
        IO.println("I like " + foods[i] + "!");
    }
}
