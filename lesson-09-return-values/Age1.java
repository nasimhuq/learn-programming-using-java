void main() {
    int age = Integer.parseInt(IO.readln("How old are you? "));
    printAgeNextYear(age);
}

void printAgeNextYear(int age) {
    IO.println("Next year you will be " + (age + 1));
}
