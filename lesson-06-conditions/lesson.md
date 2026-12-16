# Lesson 6: Conditions (if / else)

## Goal

Make the bot **answer differently** depending on what the friend says.

---

## Step 1: The bot always says the same thing

From Lesson 4: [`Coffee1.java`](Coffee1.java)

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

**The problem:** a real friend wouldn't say "You like coffee: true". They'd say "Me too!" if you like coffee, or "How about tea?" if you don't. The bot needs to **choose** what to say.

---

## Step 2: Choose with `if` and `else`

[`Coffee2.java`](Coffee2.java)

```java
void main() {
    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));

    if (likesCoffee) {
        IO.println("Me too! Coffee is the best.");
    } else {
        IO.println("No problem. How about a cup of tea?");
    }
}
```

```
Do you like coffee? (true/false) true
Me too! Coffee is the best.
```

```
Do you like coffee? (true/false) false
No problem. How about a cup of tea?
```

- `if (likesCoffee)`: if this is `true`, run the lines in the first `{ }`.
- `else`: otherwise, run the lines in the second `{ }`.
- Only **one** of the two runs, never both.

---

## Step 3: Comparing numbers

Let's tell the friend whether they can vote. We need to ask: **is the age 18 or more?**

[`Vote.java`](Vote.java)

```java
void main() {
    int age = Integer.parseInt(IO.readln("How old are you? "));

    if (age >= 18) {
        IO.println("You are old enough to vote.");
    } else {
        IO.println("You can vote in " + (18 - age) + " years.");
    }
}
```

```
How old are you? 25
You are old enough to vote.
```

```
How old are you? 15
You can vote in 3 years.
```

`age >= 18` is a question with a `true` or `false` answer. The symbols that ask these questions are called **comparison operators**:

| Operator | Means | Example (age is 25) | Answer |
|----------|-------|---------------------|--------|
| `==` | is equal to | `age == 18` | `false` |
| `!=` | is not equal to | `age != 18` | `true` |
| `>` | is greater than | `age > 18` | `true` |
| `<` | is less than | `age < 18` | `false` |
| `>=` | is greater than or equal to | `age >= 18` | `true` |
| `<=` | is less than or equal to | `age <= 18` | `false` |

> `=` writes on the paper. `==` asks "are these equal?". Writing `if (age = 18)` is a mistake, and Java tells you so.

---

## Step 4: More than two choices (`else if`)

Is a cup of coffee cheap, fair, or expensive? That's three answers.

[`Price.java`](Price.java)

```java
void main() {
    double price = Double.parseDouble(IO.readln("How much is a cup of coffee? "));

    if (price < 2) {
        IO.println("That's cheap!");
    } else if (price < 5) {
        IO.println("That's a fair price.");
    } else {
        IO.println("Wow, that's expensive!");
    }
}
```

```
How much is a cup of coffee? 3.5
That's a fair price.
```

Java checks from the top. The **first** condition that's `true` wins, and the rest are skipped. If none are `true`, the `else` runs.

---

## Step 5: Two conditions at once (`&&` and `||`)

The bot should only suggest coffee to someone who is **18 or older AND likes coffee**.

[`CoffeeDate.java`](CoffeeDate.java)

```java
void main() {
    int age = Integer.parseInt(IO.readln("How old are you? "));
    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));

    if (age >= 18 && likesCoffee) {
        IO.println("Let's grab a coffee sometime!");
    } else {
        IO.println("Let's grab a juice sometime!");
    }
}
```

```
How old are you? 25
Do you like coffee? (true/false) true
Let's grab a coffee sometime!
```

| Operator | Means | `true` when |
|----------|-------|-------------|
| `&&` | and | **both** sides are `true` |
| `\|\|` | or | **at least one** side is `true` |
| `!` | not | flips `true` to `false`, and `false` to `true` |

---

## Putting it together: JavaBot

[`ChatBot.java`](ChatBot.java)

```java
void main() {
    IO.println("Hi! I'm JavaBot.");
    String friend = IO.readln("What is your name? ");
    IO.println("Nice to meet you, " + friend + "!");

    int age = Integer.parseInt(IO.readln("How old are you? "));
    if (age >= 18) {
        IO.println("You are old enough to vote.");
    } else {
        IO.println("You can vote in " + (18 - age) + " years.");
    }

    boolean likesCoffee = Boolean.parseBoolean(IO.readln("Do you like coffee? (true/false) "));
    if (likesCoffee) {
        IO.println("Me too!");
        double price = Double.parseDouble(IO.readln("How much is a cup where you live? "));
        if (price < 2) {
            IO.println("That's cheap!");
        } else if (price < 5) {
            IO.println("That's a fair price.");
        } else {
            IO.println("Wow, that's expensive!");
        }
    } else {
        IO.println("No problem. Tea is nice too.");
    }

    if (age >= 18 && likesCoffee) {
        IO.println("Let's grab a coffee sometime, " + friend + "!");
    } else {
        IO.println("Let's grab a juice sometime, " + friend + "!");
    }
}
```

Two friends, two different conversations:

```
Hi! I'm JavaBot.
What is your name? Farah
Nice to meet you, Farah!
How old are you? 25
You are old enough to vote.
Do you like coffee? (true/false) true
Me too!
How much is a cup where you live? 3.5
That's a fair price.
Let's grab a coffee sometime, Farah!
```

```
Hi! I'm JavaBot.
What is your name? Sam
Nice to meet you, Sam!
How old are you? 15
You can vote in 3 years.
Do you like coffee? (true/false) false
No problem. Tea is nice too.
Let's grab a juice sometime, Sam!
```

Notice that the bot only asks about the price if the friend likes coffee. An `if` can sit inside another `if`.

---

## Exercise

Write a **WeatherBot** that asks for the temperature in Celsius and answers:

- below 10: `Brr, it's cold. Wear a jacket!`
- below 25: `Nice weather. Enjoy your day!`
- otherwise: `It's hot. Drink lots of water!`

Solution: [`solutions/WeatherBot.java`](solutions/WeatherBot.java).

**Next:** [Lesson 7, Loops](../lesson-07-loops/lesson.md)
