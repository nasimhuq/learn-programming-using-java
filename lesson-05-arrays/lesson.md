# Lesson 5: Arrays

## Goal

Our bot wants to remember the friend's **3 favourite foods**.

---

## Step 1: One variable for each food

[`Foods1.java`](Foods1.java)

```java
void main() {
    String food1 = IO.readln("Favourite food number 1? ");
    String food2 = IO.readln("Favourite food number 2? ");
    String food3 = IO.readln("Favourite food number 3? ");

    IO.println("You like " + food1 + ", " + food2 + " and " + food3 + ".");
}
```

```
Favourite food number 1? rice
Favourite food number 2? fish
Favourite food number 3? mango
You like rice, fish and mango.
```

**The problem:** it works, but what about 10 foods? Or 100? We'd need 100 pieces of paper, each with its own label: `food1`, `food2`, ... `food100`. That's a lot to keep track of.

---

## Step 2: One list for all the foods (an array)

In real life we wouldn't use 100 separate pieces of paper. We'd use **one sheet** with numbered lines, and label the sheet `foods`.

```
  label: foods
 +---+---------+
 | 0 | rice    |
 | 1 | fish    |
 | 2 | mango   |
 +---+---------+
```

In a program, this sheet is called an **array**. Each line has a number, called its **index**. The numbering starts at **0**, not 1.

[`Foods2.java`](Foods2.java)

```java
void main() {
    String[] foods = new String[3];

    foods[0] = IO.readln("Favourite food number 1? ");
    foods[1] = IO.readln("Favourite food number 2? ");
    foods[2] = IO.readln("Favourite food number 3? ");

    IO.println("You like " + foods[0] + ", " + foods[1] + " and " + foods[2] + ".");
    IO.println("That's " + foods.length + " foods.");
}
```

```
Favourite food number 1? rice
Favourite food number 2? fish
Favourite food number 3? mango
You like rice, fish and mango.
That's 3 foods.
```

- `String[] foods`: a sheet labelled `foods` that holds text. The `[]` means "a list of".
- `new String[3]`: the sheet has 3 lines.
- `foods[0] = ...`: write on line 0.
- `foods[0]`: read line 0.
- `foods.length`: how many lines the sheet has.

---

## Step 3: Filling the array right away

If we already know the values, we can write them all at once:

[`Foods3.java`](Foods3.java)

```java
void main() {
    String[] foods = {"rice", "fish", "mango"};

    IO.println("First: " + foods[0]);
    IO.println("Last: " + foods[2]);
    IO.println(foods[3]);
}
```

```
First: rice
Last: mango
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
```

The sheet has 3 lines: 0, 1 and 2. There is no line 3, so Java stops with an error.

> 3 items → indexes 0, 1, 2. The last index is always one less than the length.

---

## Putting it together: FoodBot

[`FoodBot.java`](FoodBot.java)

```java
void main() {
    IO.println("Hi! I'm FoodBot.");
    String friend = IO.readln("What is your name? ");
    IO.println("Nice to meet you, " + friend + "! Tell me your 3 favourite foods.");

    String[] foods = new String[3];
    foods[0] = IO.readln("Number 1? ");
    foods[1] = IO.readln("Number 2? ");
    foods[2] = IO.readln("Number 3? ");

    IO.println("Yum! " + foods[0] + " is your top favourite.");
    IO.println("I'd love to try " + foods[1] + " and " + foods[2] + " too.");
    IO.println("I've saved all " + foods.length + " of them. Bye, " + friend + "!");
}
```

```
Hi! I'm FoodBot.
What is your name? Farah
Nice to meet you, Farah! Tell me your 3 favourite foods.
Number 1? biryani
Number 2? pizza
Number 3? mango
Yum! biryani is your top favourite.
I'd love to try pizza and mango too.
I've saved all 3 of them. Bye, Farah!
```

---

## Exercise

Ask for the names of 3 friends, store them in an array, then say hello to each one.

Solution: [`solutions/FriendsBot.java`](solutions/FriendsBot.java).

**Next:** [Lesson 6, Conditions](../lesson-06-conditions/lesson.md)
