# Lesson 7: Loops

## Goal

Let the bot **repeat** things without us writing the same line over and over.

---

## Step 1: The same line, again and again

From Lesson 5: [`Foods1.java`](Foods1.java)

```java
void main() {
    String[] foods = new String[3];
    foods[0] = IO.readln("Number 1? ");
    foods[1] = IO.readln("Number 2? ");
    foods[2] = IO.readln("Number 3? ");

    IO.println("I like " + foods[0] + "!");
    IO.println("I like " + foods[1] + "!");
    IO.println("I like " + foods[2] + "!");
}
```

**The problem:** the lines are almost the same. Only the number changes. For 100 foods we'd write 200 lines. We want to say: "do this line once for each food".

---

## Step 2: Repeat with `for`

[`Count.java`](Count.java)

```java
void main() {
    for (int i = 1; i <= 5; i++) {
        IO.println("Number " + i);
    }
}
```

```
Number 1
Number 2
Number 3
Number 4
Number 5
```

`for (int i = 1; i <= 5; i++)` has three parts:

| Part | Means |
|------|-------|
| `int i = 1` | Start: a counter paper `i`, starting at 1. |
| `i <= 5` | Keep going while this is `true`. |
| `i++` | After each round, add 1 to `i` (same as `i = i + 1`). |

The lines inside `{ }` run once for each round. Each run is called an **iteration**.

---

## Step 3: Loop over the array

The counter `i` can be the line number of the array.

[`Foods2.java`](Foods2.java)

```java
void main() {
    String[] foods = new String[3];

    for (int i = 0; i < foods.length; i++) {
        foods[i] = IO.readln("Number " + (i + 1) + "? ");
    }

    for (int i = 0; i < foods.length; i++) {
        IO.println("I like " + foods[i] + "!");
    }
}
```

```
Number 1? rice
Number 2? fish
Number 3? mango
I like rice!
I like fish!
I like mango!
```

- `i` goes 0, 1, 2: the array's line numbers.
- `i < foods.length` stops before 3, so we never ask for a line that doesn't exist.
- `(i + 1)` shows the friend 1, 2, 3 instead of 0, 1, 2.

Want 100 foods? Change `3` to `100`. Nothing else changes.

---

## Step 4: Repeat until something happens (`while`)

A chat doesn't have a fixed number of messages. It goes on **until the friend says bye**. For that we use `while`.

[`Chat.java`](Chat.java)

```java
void main() {
    String message = IO.readln("You: ");

    while (!message.equals("bye")) {
        IO.println("Bot: You said: " + message);
        message = IO.readln("You: ");
    }

    IO.println("Bot: Bye! Talk to you soon.");
}
```

```
You: hello
Bot: You said: hello
You: how are you?
Bot: You said: how are you?
You: bye
Bot: Bye! Talk to you soon.
```

- `while (...)`: keep repeating the lines in `{ }` as long as this is `true`.
- `message.equals("bye")`: is the text exactly `bye`? For text, use `.equals(...)`, not `==`.
- `!` means "not", so `!message.equals("bye")` means "the message is **not** bye".
- Inside the loop we read the next message. Without that line, `message` never changes and the loop never ends.

> **for** or **while**? Use `for` when you know how many times (3 foods). Use `while` when you repeat until something happens (until bye).

---

## Putting it together: JavaBot

[`ChatBot.java`](ChatBot.java)

```java
void main() {
    IO.println("Hi! I'm JavaBot.");
    String friend = IO.readln("What is your name? ");

    int count = Integer.parseInt(IO.readln("How many favourite foods do you have? "));
    String[] foods = new String[count];

    for (int i = 0; i < foods.length; i++) {
        foods[i] = IO.readln("Food " + (i + 1) + "? ");
    }

    IO.println("Let me read them back:");
    for (int i = 0; i < foods.length; i++) {
        IO.println((i + 1) + ". " + foods[i]);
    }

    IO.println("Now let's chat! Type bye when you're done.");
    String message = IO.readln(friend + ": ");

    while (!message.equals("bye")) {
        if (message.equals("hi")) {
            IO.println("JavaBot: Hi again, " + friend + "!");
        } else if (message.equals("hungry")) {
            IO.println("JavaBot: How about some " + foods[0] + "?");
        } else {
            IO.println("JavaBot: Tell me more!");
        }
        message = IO.readln(friend + ": ");
    }

    IO.println("JavaBot: Bye, " + friend + "!");
}
```

```
Hi! I'm JavaBot.
What is your name? Farah
How many favourite foods do you have? 3
Food 1? biryani
Food 2? pizza
Food 3? mango
Let me read them back:
1. biryani
2. pizza
3. mango
Now let's chat! Type bye when you're done.
Farah: hi
JavaBot: Hi again, Farah!
Farah: hungry
JavaBot: How about some biryani?
Farah: I like Java
JavaBot: Tell me more!
Farah: bye
JavaBot: Bye, Farah!
```

The friend now decides how many foods there are, and how long the chat lasts.

---

## Exercise

Ask for a number and print its times table from 1 to 10:

```
Which times table? 7
7 x 1 = 7
7 x 2 = 14
...
7 x 10 = 70
```

Solution: [`solutions/TimesTable.java`](solutions/TimesTable.java).

**Next:** [Lesson 8, Functions](../lesson-08-functions/lesson.md)
