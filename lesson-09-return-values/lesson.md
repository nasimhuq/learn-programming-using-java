# Lesson 9: Functions that give back a result

## Goal

Let a function **calculate** something and **give the result back** to us, so we can use it however we like.

---

## Step 1: A function that only prints

[`Age1.java`](Age1.java)

```java
void main() {
    int age = Integer.parseInt(IO.readln("How old are you? "));
    printAgeNextYear(age);
}

void printAgeNextYear(int age) {
    IO.println("Next year you will be " + (age + 1));
}
```

```
How old are you? 17
Next year you will be 18
```

**The problem:** the function works out 18, prints it, and that's it. What if we want to **check** whether the friend can vote next year? The number went straight to the screen. We can't use it again.

---

## Step 2: Give the result back with `return`

[`Age2.java`](Age2.java)

```java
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
```

```
How old are you? 17
Next year you will be 18
You can vote next year!
```

- `int ageIn(...)`: the word before the name is the type of the result. `int` means "this function gives back a whole number". (`void` means "gives back nothing".)
- `return age + years;`: work out the answer and hand it back.
- `int nextYear = ageIn(age, 1);`: call the function, and write the answer on a paper called `nextYear`.

Now `main` decides what to do with the answer: print it, compare it, or both.

---

## Step 3: Pure functions

[`Pure.java`](Pure.java)

```java
void main() {
    IO.println(greeting("Farah"));
    IO.println(greeting("Sam"));
    IO.println(canVote(25));
    IO.println(canVote(15));
}

String greeting(String name) {
    return "Nice to meet you, " + name + "!";
}

boolean canVote(int age) {
    return age >= 18;
}
```

```
Nice to meet you, Farah!
Nice to meet you, Sam!
true
false
```

`greeting` and `canVote` are **pure functions**:

1. **Same input, same output.** `canVote(25)` is `true` every time.
2. **They only use their parameters.** They don't read or change any paper outside themselves.
3. **They don't print or ask anything.** They just calculate and return.

Pure functions are easy to understand and easy to test: give an input, check the output. So we try to do our thinking in pure functions, and keep the printing and asking (`IO.println`, `IO.readln`) in `main`.

> In Lesson 8, `welcome()` wrote on the shared paper `friend` and asked a question. That made it useful, but **not** pure.

---

## Step 4: One function's result into another function

A returned value can go straight in as the parameter of another function.

[`Compose.java`](Compose.java)

```java
void main() {
    int age = 17;

    IO.println(canVote(ageIn(age, 1)));
    IO.println(botLine(greeting("Farah")));
}

String botLine(String text) {
    return "JavaBot: " + text;
}

// ageIn, canVote and greeting are the same as before
```

```
true
JavaBot: Nice to meet you, Farah!
```

Java works from the **inside out**:

```
canVote(ageIn(17, 1))
canVote(18)
true
```

```
botLine(greeting("Farah"))
botLine("Nice to meet you, Farah!")
"JavaBot: Nice to meet you, Farah!"
```

Small functions, each doing one job, joined together to do a bigger job.

---

## Step 5: Built-in functions

Java comes with many ready-made functions. You've already used some: `Integer.parseInt(...)` and `message.equals(...)`.

[`BuiltIns.java`](BuiltIns.java)

| Function | Gives back | Example | Result |
|----------|------------|---------|--------|
| `Math.max(a, b)` | the bigger number | `Math.max(3, 8)` | `8` |
| `Math.min(a, b)` | the smaller number | `Math.min(3, 8)` | `3` |
| `Math.round(x)` | nearest whole number | `Math.round(3.7)` | `4` |
| `Math.abs(x)` | the number without its minus sign | `Math.abs(-5)` | `5` |
| `text.trim()` | the text without spaces at the ends | `"  Farah ".trim()` | `"Farah"` |
| `text.length()` | how many characters | `"Farah".length()` | `5` |
| `text.toUpperCase()` | the text in capitals | `"Farah".toUpperCase()` | `"FARAH"` |
| `text.toLowerCase()` | the text in small letters | `"BYE".toLowerCase()` | `"bye"` |
| `text.equalsIgnoreCase(other)` | equal, ignoring capitals | `"Bye".equalsIgnoreCase("bye")` | `true` |

These are pure too: `Math.max(3, 8)` is always `8`. And they can be joined like ours: `name.trim().toUpperCase()`.

---

## Putting it together: JavaBot

All the thinking is in small pure functions. `main` only asks, prints, and loops.

[`ChatBot.java`](ChatBot.java)

```java
void main() {
    IO.println(botLine("Hi! I'm JavaBot."));
    String friend = IO.readln("What is your name? ").trim();
    IO.println(botLine(greeting(friend)));

    int age = Integer.parseInt(IO.readln("How old are you? ").trim());
    IO.println(botLine(voteMessage(age)));

    String food = IO.readln("What's your favourite food? ").trim();

    IO.println(botLine("Let's chat! Type bye when you're done."));
    String message = IO.readln(friend + ": ");
    while (!isBye(message)) {
        IO.println(botLine(reply(message, friend, food)));
        message = IO.readln(friend + ": ");
    }
    IO.println(botLine("Bye, " + friend + "!"));
}

String botLine(String text) {
    return "JavaBot: " + text;
}

String greeting(String name) {
    return "Nice to meet you, " + name + "!";
}

int ageIn(int age, int years) {
    return age + years;
}

boolean canVote(int age) {
    return age >= 18;
}

String voteMessage(int age) {
    if (canVote(age)) {
        return "You can vote.";
    } else if (canVote(ageIn(age, 1))) {
        return "You can vote next year!";
    } else {
        return "You can vote in " + (18 - age) + " years.";
    }
}

String clean(String text) {
    return text.trim().toLowerCase();
}

boolean isBye(String message) {
    return clean(message).equals("bye");
}

String reply(String message, String friend, String food) {
    String m = clean(message);
    if (m.equals("hi")) {
        return "Hi again, " + friend + "!";
    } else if (m.equals("hungry")) {
        return "How about some " + food + "?";
    } else {
        return "You typed " + m.length() + " characters. Tell me more!";
    }
}
```

```
JavaBot: Hi! I'm JavaBot.
What is your name? Farah
JavaBot: Nice to meet you, Farah!
How old are you? 17
JavaBot: You can vote next year!
What's your favourite food? biryani
JavaBot: Let's chat! Type bye when you're done.
Farah: HI
JavaBot: Hi again, Farah!
Farah: Hungry
JavaBot: How about some biryani?
Farah: I like Java
JavaBot: You typed 11 characters. Tell me more!
Farah: Bye
JavaBot: Bye, Farah!
```

Thanks to `clean`, the bot now understands `HI`, `Hungry ` and `Bye`, not only `hi`, `hungry` and `bye`.

---

## Exercise

Write a pure function `int biggest(int a, int b, int c)` that returns the biggest of three numbers. Use `Math.max`. Hint: you can put one `Math.max` inside another.

Solution: [`solutions/Biggest.java`](solutions/Biggest.java).

**Next:** [Lesson 10, Grouping data with records](../lesson-10-records/lesson.md)
