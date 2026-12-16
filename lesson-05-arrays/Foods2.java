void main() {
    String[] foods = new String[3];

    foods[0] = IO.readln("Favourite food number 1? ");
    foods[1] = IO.readln("Favourite food number 2? ");
    foods[2] = IO.readln("Favourite food number 3? ");

    IO.println("You like " + foods[0] + ", " + foods[1] + " and " + foods[2] + ".");
    IO.println("That's " + foods.length + " foods.");
}
