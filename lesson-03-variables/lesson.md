# Lesson 3: Variables

## Goal

Greet the user by name.

---

## Step 1

[`Greeting1.java`](Greeting1.java)

```java
void main() {
    IO.println("Hello, World!");
}
```

```
Hello, World!
```

**The problem:** it says the same thing to everyone. It would be better to ask the user for their name and greet them with it.

---

## Step 2

To greet someone by name, we need to ask for it and **remember** it. If we don't keep it somewhere, it's lost as soon as the user types it.

In real life, when someone tells us her name is `Farah`, we write `Farah` on a piece of paper so we don't forget. We label the paper `friend`. Later, when she phones, we read the name from the paper labelled `friend` and say "Hello Farah!".

In a program, the piece of paper is called a **variable**, and the label is the variable's **name**.

[`Greeting2.java`](Greeting2.java)

```java
void main() {
    IO.println("Hello, World!");
    var friend = IO.readln("What is your name? ");
    IO.println("Nice to meet you, " + friend + "!");
}
```

```
Hello, World!
What is your name? Farah
Nice to meet you, Farah!
```

- `IO.readln("What is your name? ")` asks the question and reads what the user types.
- `var friend = ...` writes the answer on a paper labelled `friend`.
- `"Nice to meet you, " + friend + "!"` reads the paper and joins the pieces together.

> `friend` without quotes means "read the paper". `"friend"` with quotes is just the word *friend*.

---

## Exercises

1. Ask for a name and a city, then print `Hello Farah from Dhaka!`

Solutions: [`solutions`](solutions/).

**Next:** [Lesson 4, Data types](../lesson-04-data-types/lesson.md)
