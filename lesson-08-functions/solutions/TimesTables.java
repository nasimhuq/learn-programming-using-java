void main() {
    printTimesTable(2);
    printTimesTable(3);
}

void printTimesTable(int number) {
    IO.println("The " + number + " times table:");
    for (int i = 1; i <= 10; i++) {
        IO.println(number + " x " + i + " = " + (number * i));
    }
}
