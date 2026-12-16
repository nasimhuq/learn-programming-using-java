void main() {
    int age = Integer.parseInt(IO.readln("How old are you? "));
    int nextYear = ageIn(age, 1);

    IO.println("Next year you will be " + nextYear);
    if (nextYear >= 18) {
        IO.println("You can vote next year!");
    }
}

int ageIn(int age, int years) {
    return age + years;
}
