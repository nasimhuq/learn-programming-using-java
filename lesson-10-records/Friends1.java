void main() {
    String name1 = "Farah";
    int age1 = 25;
    String food1 = "biryani";

    String name2 = "Sam";
    int age2 = 15;
    String food2 = "pizza";

    IO.println(describe(name1, age1, food1));
    IO.println(describe(name2, age2, food2));
}

String describe(String name, int age, String food) {
    return name + " is " + age + " and loves " + food + ".";
}
