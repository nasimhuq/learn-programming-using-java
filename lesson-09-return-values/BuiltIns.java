void main() {
    // Math
    IO.println(Math.max(3, 8));        // the bigger number
    IO.println(Math.min(3, 8));        // the smaller number
    IO.println(Math.round(3.7));       // round to the nearest whole number
    IO.println(Math.abs(-5));          // remove the minus sign

    // Text
    String name = "  Farah ";
    IO.println(name.trim());                  // remove spaces at both ends
    IO.println(name.trim().length());         // how many characters
    IO.println(name.trim().toUpperCase());    // capital letters
    IO.println("BYE".toLowerCase());          // small letters
    IO.println("Bye".equalsIgnoreCase("bye")); // equal, ignoring capitals
}
