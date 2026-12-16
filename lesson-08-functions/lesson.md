# Lesson 8: Functions

## Goal

Make JavaBot's code **easier to read**, and stop writing the same lines again and again.

---

## Step 1: One long `main`

Our JavaBot from Lesson 7 is in [`ChatBot1.java`](ChatBot1.java). Everything is inside `main`: greeting, asking for foods, reading them back, chatting. It's about 35 lines.

**The problem:** to find the part that does the chatting, you have to read the whole thing. It's like a book with no chapters.

---

## Step 2: Break `main` into smaller functions

A **function** is a group of lines with a name. You write it once, then **call** it by its name to run it. (Java calls functions **methods**. Both words mean the same thing here.)

[`ChatBot2.java`](ChatBot2.java)

```java
String friend;
String[] foods;

void main() {
    welcome();
    askFoods();
    readBackFoods();
    chat();
}

void welcome() {
    IO.println("Hi! I'm JavaBot.");
    friend = IO.readln("What is your name? ");
}

void askFoods() {
    int count = Integer.parseInt(IO.readln("How many favourite foods do you have? "));
    foods = new String[count];
    for (int i = 0; i < foods.length; i++) {
        foods[i] = IO.readln("Food " + (i + 1) + "? ");
    }
}

void readBackFoods() {
    IO.println("Let me read them back:");
    for (int i = 0; i < foods.length; i++) {
        IO.println((i + 1) + ". " + foods[i]);
    }
}

void chat() {
    // the same chat loop as Lesson 7
}
```

The program does exactly the same as before. But now `main` reads like a list of chapters: welcome, ask foods, read back foods, chat.

- `void welcome() { ... }` **defines** a function called `welcome`.
- `welcome();` in `main` **calls** it: Java jumps to `welcome`, runs its lines, then comes back.
- `friend` and `foods` are now written **outside** all the functions, at the top. That way every function can use them. A variable created inside a function only exists inside that function.

---

## Step 3: Functions that are almost the same

Here are three replies from the bot, each in its own function.

[`Replies1.java`](Replies1.java)

```java
void main() {
    replyHi();
    replyHungry();
    replyMore();
}

void replyHi() {
    IO.println("JavaBot: Hi again!");
}

void replyHungry() {
    IO.println("JavaBot: How about some biryani?");
}

void replyMore() {
    IO.println("JavaBot: Tell me more!");
}
```

```
JavaBot: Hi again!
JavaBot: How about some biryani?
JavaBot: Tell me more!
```

**The problem:** the three functions are the same, except for the text. Every new reply would need another new function.

---

## Step 4: One function, different values (parameters)

Give the function a **parameter**: a paper it receives each time it's called.

[`Replies2.java`](Replies2.java)

```java
void main() {
    botSays("Hi again!");
    botSays("How about some biryani?");
    botSays("Tell me more!");
}

void botSays(String text) {
    IO.println("JavaBot: " + text);
}
```

Same output, one function.

- `void botSays(String text)`: when called, write the value you're given on a paper called `text`.
- `botSays("Hi again!")`: call it, and `text` gets `"Hi again!"`.
- Each call can pass a different value.

### More than one parameter

Separate them with commas.

[`FoodList.java`](FoodList.java)

```java
void main() {
    printFood(1, "biryani");
    printFood(2, "pizza");
    printFood(3, "mango");
}

void printFood(int number, String food) {
    IO.println(number + ". " + food);
}
```

```
1. biryani
2. pizza
3. mango
```

The values are matched in order: the first goes to `number`, the second to `food`.

---

## Putting it together: JavaBot

[`ChatBot3.java`](ChatBot3.java)

```java
String friend;
String[] foods;

void main() {
    welcome();
    askFoods();
    readBackFoods();
    chat();
}

void botSays(String text) {
    IO.println("JavaBot: " + text);
}

void printFood(int number, String food) {
    IO.println(number + ". " + food);
}

void welcome() {
    botSays("Hi! I'm JavaBot.");
    friend = IO.readln("What is your name? ");
}

void askFoods() {
    int count = Integer.parseInt(IO.readln("How many favourite foods do you have? "));
    foods = new String[count];
    for (int i = 0; i < foods.length; i++) {
        foods[i] = IO.readln("Food " + (i + 1) + "? ");
    }
}

void readBackFoods() {
    botSays("Let me read them back:");
    for (int i = 0; i < foods.length; i++) {
        printFood(i + 1, foods[i]);
    }
}

void chat() {
    botSays("Now let's chat! Type bye when you're done.");
    String message = IO.readln(friend + ": ");
    while (!message.equals("bye")) {
        if (message.equals("hi")) {
            botSays("Hi again, " + friend + "!");
        } else if (message.equals("hungry")) {
            botSays("How about some " + foods[0] + "?");
        } else {
            botSays("Tell me more!");
        }
        message = IO.readln(friend + ": ");
    }
    botSays("Bye, " + friend + "!");
}
```

```
JavaBot: Hi! I'm JavaBot.
What is your name? Farah
How many favourite foods do you have? 3
Food 1? biryani
Food 2? pizza
Food 3? mango
JavaBot: Let me read them back:
1. biryani
2. pizza
3. mango
JavaBot: Now let's chat! Type bye when you're done.
Farah: hungry
JavaBot: How about some biryani?
Farah: bye
JavaBot: Bye, Farah!
```

Want the bot to be called "ChefBot"? Change one line in `botSays`, and every reply changes.

---

## Exercise

Write a function `printTimesTable(int number)` that prints the times table of `number` from 1 to 10. Call it twice from `main`, for 2 and for 3.

Solution: [`solutions/TimesTables.java`](solutions/TimesTables.java).

**Next:** [Lesson 9, Functions that give back a result](../lesson-09-return-values/lesson.md)
