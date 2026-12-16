void main() {
    double temperature = Double.parseDouble(IO.readln("What's the temperature outside (in Celsius)? "));

    if (temperature < 10) {
        IO.println("Brr, it's cold. Wear a jacket!");
    } else if (temperature < 25) {
        IO.println("Nice weather. Enjoy your day!");
    } else {
        IO.println("It's hot. Drink lots of water!");
    }
}
