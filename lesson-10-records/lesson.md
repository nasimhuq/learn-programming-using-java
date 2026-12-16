# Lesson 10: Grouping data with records

## Goal

Keep everything about one friend **together**, and keep the functions that work on a friend **with** that data.

---

## Step 1: Loose papers everywhere

[`Friends1.java`](Friends1.java)

```java
void main() {
    String name1 = "Farah";
    int age1 = 25;
    String food1 = "biryani";

    String name2 = "Sam";
    int age2 = 15;
    String food2 = "pizza";

    IO.println(describe(name1, age1, food1));
    IO.println(describe(name2, age2, food2));
}

String describe(String name, int age, String food) {
    return name + " is " + age + " and loves " + food + ".";
}
```

```
Farah is 25 and loves biryani.
Sam is 15 and loves pizza.
```

**The problem:** each friend is three separate papers. A second friend doubles them, ten friends make thirty. Nothing says that `age2` belongs with `name2`, and it's easy to mix them up: `describe(name1, age2, food1)`.

---

## Step 2: One card per friend (a record)

In real life we'd keep an **index card** for each friend, with their name, age and food written on it.

```
 +---------------------+
 | Friend              |
 |  name: Farah        |
 |  age:  25           |
 |  food: biryani      |
 +---------------------+
```

In Java, the design of the card is a **record**.

[`Friends2.java`](Friends2.java)

```java
record Friend(String name, int age, String food) {}

void main() {
    Friend farah = new Friend("Farah", 25, "biryani");
    Friend sam = new Friend("Sam", 15, "pizza");

    IO.println(farah);
    IO.println(farah.name());
    IO.println(sam.age());

    IO.println(describe(farah));
    IO.println(describe(sam));
}

String describe(Friend friend) {
    return friend.name() + " is " + friend.age() + " and loves " + friend.food() + ".";
}
```

```
Friend[name=Farah, age=25, food=biryani]
Farah
15
Farah is 25 and loves biryani.
Sam is 15 and loves pizza.
```

- `record Friend(String name, int age, String food) {}`: the design of the card. It says what every `Friend` card has.
- `new Friend("Farah", 25, "biryani")`: fill in a new card. The values go in the same order as the design.
- `Friend farah = ...`: `Friend` is now a type, just like `String` or `int`.
- `farah.name()`: read the name from Farah's card.
- `describe(Friend friend)`: one parameter instead of three. You pass the whole card.

---

## Step 3: Cards can't be changed

Once a card is written, it stays the same. Trying `farah.age = 26;` gives:

```
error: cannot assign a value to final variable age
```

So how do we handle a birthday? We **write a new card**.

[`Birthday.java`](Birthday.java)

```java
record Friend(String name, int age, String food) {}

void main() {
    Friend farah = new Friend("Farah", 25, "biryani");
    Friend olderFarah = birthday(farah);

    IO.println(farah);
    IO.println(olderFarah);
}

Friend birthday(Friend friend) {
    return new Friend(friend.name(), friend.age() + 1, friend.food());
}
```

```
Friend[name=Farah, age=25, food=biryani]
Friend[name=Farah, age=26, food=biryani]
```

`birthday` is a pure function: it gives back a new card and leaves the old one as it was. This fits the pure style from Lesson 9.

---

## Step 4: Put the functions on the card

`describe` and `birthday` only make sense for a `Friend`. So let's put them **inside** the record.

[`Friends3.java`](Friends3.java)

```java
record Friend(String name, int age, String food) {

    boolean canVote() {
        return age >= 18;
    }

    String describe() {
        return name + " is " + age + " and loves " + food + ".";
    }

    Friend birthday() {
        return new Friend(name, age + 1, food);
    }
}

void main() {
    Friend sam = new Friend("Sam", 17, "pizza");

    IO.println(sam.describe());
    IO.println(sam.canVote());

    Friend olderSam = sam.birthday();
    IO.println(olderSam.describe());
    IO.println(olderSam.canVote());
}
```

```
Sam is 17 and loves pizza.
false
Sam is 18 and loves pizza.
true
```

- Inside the record, a function can use `name`, `age` and `food` directly. They are this card's own values.
- So the functions need no parameters: `sam.canVote()` asks Sam's card.
- `describe(sam)` became `sam.describe()`: "Sam, describe yourself".

The data and the functions that work on it now live in one place. A record is a simple kind of **class**: a design that bundles data and functions together.

---

## Putting it together: JavaBot meets several friends

[`ChatBot.java`](ChatBot.java)

```java
record Friend(String name, int age, String food) {

    boolean canVote() {
        return age >= 18;
    }

    String greeting() {
        return "Nice to meet you, " + name + "!";
    }

    String voteMessage() {
        if (canVote()) {
            return name + " can vote.";
        } else {
            return name + " can vote in " + (18 - age) + " years.";
        }
    }

    String foodIdea() {
        return "How about some " + food + ", " + name + "?";
    }
}

void main() {
    IO.println(botLine("Hi! I'm JavaBot."));
    int count = Integer.parseInt(IO.readln("How many friends are here? ").trim());
    Friend[] friends = new Friend[count];

    for (int i = 0; i < friends.length; i++) {
        friends[i] = askFriend(i + 1);
        IO.println(botLine(friends[i].greeting()));
    }

    IO.println(botLine("Here's what I remember:"));
    for (int i = 0; i < friends.length; i++) {
        IO.println(botLine(friends[i].voteMessage()));
        IO.println(botLine(friends[i].foodIdea()));
    }
}

Friend askFriend(int number) {
    String name = IO.readln("Friend " + number + ", what is your name? ").trim();
    int age = Integer.parseInt(IO.readln("How old are you? ").trim());
    String food = IO.readln("Favourite food? ").trim();
    return new Friend(name, age, food);
}

String botLine(String text) {
    return "JavaBot: " + text;
}
```

```
JavaBot: Hi! I'm JavaBot.
How many friends are here? 2
Friend 1, what is your name? Farah
How old are you? 25
Favourite food? biryani
JavaBot: Nice to meet you, Farah!
Friend 2, what is your name? Sam
How old are you? 15
Favourite food? pizza
JavaBot: Nice to meet you, Sam!
JavaBot: Here's what I remember:
JavaBot: Farah can vote.
JavaBot: How about some biryani, Farah?
JavaBot: Sam can vote in 3 years.
JavaBot: How about some pizza, Sam?
```

`Friend[] friends` is an array of cards: one sheet with a card on each line. Everything from earlier lessons works together: arrays, loops, conditions, functions and records.

---

## Exercise

Make a record `Pet(String name, int age, String kind)` with two functions:

- `describe()` returns e.g. `Milo is a 3 year old cat.`
- `birthday()` returns a new `Pet` one year older.

Solution: [`solutions/PetBot.java`](solutions/PetBot.java).
