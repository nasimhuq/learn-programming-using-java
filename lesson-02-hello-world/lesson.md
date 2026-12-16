# Lesson 2: Hello World

## Goal

Write your first program and run it.

## Write it

Create a file called `HelloWorld.java` in your `java-course` folder and type:

```java
void main() {
    IO.println("Hello, World!");
}
```

## Run it

In the terminal, inside the `java-course` folder:

```
java HelloWorld.java
```

```
Hello, World!
```

## What each line means

- `void main() { ... }`: the starting point. Java runs the lines between `{` and `}`.
- `IO.println("...")`: print the text in quotes on the screen, then move to a new line.
- `;`: the end of an instruction, like a full stop.

## More than one line

The lines run from top to bottom, in order. See [`AboutMe.java`](AboutMe.java):

```java
void main() {
    IO.println("My name is Sam.");
    IO.println("I am learning Java.");
    IO.println("This is my second program!");
}
```

## `print` vs `println`

`println` moves to a new line after printing; `print` stays on the same line. See [`PrintVsPrintln.java`](PrintVsPrintln.java):

```java
void main() {
    IO.print("One ");
    IO.print("Two ");
    IO.println("Three");
    IO.println("Four");
}
```

```
One Two Three
Four
```

## Comments

Anything after `//` is a note for humans. Java ignores it.

```java
// This line is ignored
```

## Common mistakes

| Mistake | Error |
|---------|-------|
| Missing `;` | `';' expected` |
| `io` instead of `IO` | `cannot find symbol` (Java cares about capital letters) |
| Missing closing `"` | `unclosed string literal` |

The error shows the file name and line number, for example `HelloWorld.java:2: error: ...`. Fix the first error first.

## Exercises

1. Print your name, city and favourite food, each on its own line.
2. Draw a box:
   ```
   +-------+
   |  Hi!  |
   +-------+
   ```

Solutions: [`solutions`](solutions/).

**Next:** [Lesson 3, Variables](../lesson-03-variables/lesson.md)
