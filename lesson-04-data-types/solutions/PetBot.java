void main() {
    IO.println("Hi! I'm PetBot.");

    String pet = IO.readln("What is your pet's name? ");
    int petAge = Integer.parseInt(IO.readln("How old is " + pet + "? "));
    double weight = Double.parseDouble(IO.readln("How much does " + pet + " weigh in kg? "));
    boolean isFriendly = Boolean.parseBoolean(IO.readln("Is " + pet + " friendly? (true/false) "));

    IO.println(pet + " will be " + (petAge + 1) + " next year.");
    IO.println(pet + " weighs " + weight + " kg.");
    IO.println("Friendly: " + isFriendly);
}
