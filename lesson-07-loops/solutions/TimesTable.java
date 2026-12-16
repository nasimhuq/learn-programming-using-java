void main() {
    int number = Integer.parseInt(IO.readln("Which times table? "));

    for (int i = 1; i <= 10; i++) {
        IO.println(number + " x " + i + " = " + (number * i));
    }
}
