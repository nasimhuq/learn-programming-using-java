record Pet(String name, int age, String kind) {

    String describe() {
        return name + " is a " + age + " year old " + kind + ".";
    }

    Pet birthday() {
        return new Pet(name, age + 1, kind);
    }
}

void main() {
    Pet milo = new Pet("Milo", 3, "cat");
    IO.println(milo.describe());
    IO.println(milo.birthday().describe());
}
