# Lesson 4: Data types

## Goal

Our greeting program knows the friend's name. Now let's ask for more: age, whether they like coffee, and the price of a cup.

---

## Step 1: Ask for the age

[`Age1.java`](Age1.java)

```java
void main() {
    var friend = IO.readln("What is your name? ");
    var age = IO.readln("How old are you? ");
    IO.println("Nice to meet you, " + friend + "!");
    IO.println("Next year you will be " + (age + 1));
}
```

```
What is your name? Farah
How old are you? 25
Nice to meet you, Farah!
Next year you will be 251
```

**The problem:** 251! `IO.readln` always gives us **text**. The text `"25"` plus `1` just sticks a `1` on the end, like writing it on paper. We need a paper that holds a **number**.

---

## Step 2: Store the age in an `int`

[`Age2.java`](Age2.java)

```java
void main() {
    String friend = IO.readln("What is your name? ");
    int age = Integer.parseInt(IO.readln("How old are you? "));
    IO.println("Nice to meet you, " + friend + "!");
    IO.println("Next year you will be " + (age + 1));
}
```

```
What is your name? Farah
How old are you? 25
Nice to meet you, Farah!
Next year you will be 26
```

- `String friend`: a paper for **text**.
- `int age`: a paper for a **whole number**.
- `Integer.parseInt(...)` turns the text `"25"` into the number `25`.

The kind of value a paper can hold is called its **data type**.

---

## Step 3: A number with a decimal point (`double`)

What if a cup of coffee costs `3.5`? An `int` can only hold whole numbers. For decimals we use `double`.

[`Price.java`](Price.java)

```java
void main() {
    double price = Double.parseDouble(IO.readln("How much is a cup of coffee? "));
    IO.println("Two cups cost " + (price * 2));
}
```

```
How much is a cup of coffee? 3.5
Two cups cost 7.0
```

---

## Step 4: Yes or no (`boolean`)

A `boolean` holds only `true` or `false`.

[`Coffee.java`](Coffee.java)

```java
void main() {
    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));
    IO.println("You like coffee: " + likesCoffee);
}
```

```
Do you like coffee? (true/false) true
You like coffee: true
```

> Only the word `true` gives `true`. Anything else, even `yes`, gives `false`.

---

## The data types so far

| Type | Holds | Example | From text |
|------|-------|---------|-----------|
| `String` | Text | `"Farah"` | (already text) |
| `int` | Whole numbers | `25` | `Integer.parseInt(...)` |
| `double` | Numbers with a decimal point | `3.5` | `Double.parseDouble(...)` |
| `boolean` | `true` or `false` | `true` | `Boolean.parseBoolean(...)` |
| `char` | One character, in single quotes | `'F'` | |

---

## Putting it together: a chat bot

[`ChatBot.java`](ChatBot.java)

```java
void main() {
    IO.println("Hi! I'm JavaBot.");

    String friend = IO.readln("What is your name? ");
    IO.println("Nice to meet you, " + friend + "!");

    int age = Integer.parseInt(IO.readln("How old are you? "));
    IO.println("Next year you will be " + (age + 1) + ".");

    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));
    IO.println("You like coffee: " + likesCoffee);

    double price = Double.parseDouble(IO.readln("How much is a cup of coffee where you live? "));
    IO.println("So two cups cost " + (price * 2) + ".");

    IO.println("Bye, " + friend + "! Talk to you soon.");
}
```

```
Hi! I'm JavaBot.
What is your name? Farah
Nice to meet you, Farah!
How old are you? 25
Next year you will be 26.
Do you like coffee? (true/false) true
You like coffee: true
How much is a cup of coffee where you live? 3.5
So two cups cost 7.0.
Bye, Farah! Talk to you soon.
```

---

## Exercise

Write a **PetBot** that asks for a pet's name, age, weight in kg, and whether it is friendly, then tells the user what it remembered.

Solution: [`solutions/PetBot.java`](solutions/PetBot.java).

**Next:** [Lesson 5, Arrays](../lesson-05-arrays/lesson.md)
