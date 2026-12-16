# Programming Logic with Java: Course Outline

A course for people who have never written a line of code. Java is the language we use, but the real goal is **thinking like a programmer**: breaking a problem into small, exact steps that a computer can follow.

## How the course is built

- **Audience:** complete beginners. No maths beyond basic arithmetic is needed.
- **Java version:** Java 25 or newer. Programs use the short form (`void main() { ... }`, no class) and `IO.readln` for input, both added in Java 25.
- **Tools:** Java 25, a text editor (VS Code is suggested), and a terminal. Programs are run with `java File.java`.
- **Style:** keep explanations short. Each concept is introduced to reach a goal: start with the simplest program, find its limitation, then add one thing at a time.
- **Lesson shape:** every lesson has the same parts:
  1. **Goal:** what you will be able to do by the end.
  2. **Explanation:** plain language first, everyday analogies, then the Java code.
  3. **Try it:** small runnable programs to type in (not copy-paste) and run.
  4. **Common mistakes:** the errors beginners usually hit, and what the error message means.
  5. **Exercises:** short tasks, with solutions in a separate file.
- **Logic thread:** from Module 3 onward, every lesson includes a "think first" step where the learner writes the plan in plain words (pseudocode) before writing any Java.

Lessons marked ✅ are written in full in this folder. The rest are outlined below with their goals and example programs.

---

## Module 1: Getting started

### Introduction: What is programming? ✅
Folder: [lesson-00-introduction](lesson-00-introduction/lesson.md)
- **Goal:** a short read before the lessons: what programming is, and a first look at Java's Hello World. No code to run yet.

### Lesson 1: Setting up your computer ✅
Folder: [lesson-01-setup](lesson-01-setup/lesson.md)
- **Goal:** install Java 25 and a text editor, open a terminal, check `java -version`.

### Lesson 2: Hello World ✅
Folder: [lesson-02-hello-world](lesson-02-hello-world/lesson.md)
- **Goal:** write and run a first program.
- **Topics:** `void main()`; `IO.println` and `print`; semicolons; comments; first error messages.
- **Examples:** `HelloWorld.java`, `AboutMe.java`, `PrintVsPrintln.java`.

### Lesson 3: Variables ✅
Folder: [lesson-03-variables](lesson-03-variables/lesson.md)
- **Goal:** greet the user by name.
- **Steps:** print "Hello, World!" (same for everyone) → ask the name with `IO.readln` and store it in a variable `friend` (the labelled piece of paper).
- **Examples:** `Greeting1.java`, `Greeting2.java`.

---

### Lesson 4: Data types ✅
Folder: [lesson-04-data-types](lesson-04-data-types/lesson.md)
- **Goal:** continue the greeting: ask for age, coffee preference and coffee price, and store each in the right type.
- **Steps:** age stored as text gives 25 + 1 = 251 → `int` with `Integer.parseInt` → `double` for a price → `boolean` for true/false → worked solution: a chat bot conversation.
- **Examples:** `Age1.java`, `Age2.java`, `Price.java`, `Coffee.java`, `ChatBot.java`.

### Lesson 5: Arrays ✅
Folder: [lesson-05-arrays](lesson-05-arrays/lesson.md)
- **Goal:** the bot remembers the friend's 3 favourite foods.
- **Steps:** three separate variables (what about 100?) → one array `String[] foods` (a sheet with numbered lines, starting at 0) → filling an array right away, and the out-of-bounds error → worked solution: FoodBot chat.
- **Examples:** `Foods1.java`, `Foods2.java`, `Foods3.java`, `FoodBot.java`.

### Lesson 6: Conditions (if / else) ✅
Folder: [lesson-06-conditions](lesson-06-conditions/lesson.md)
- **Goal:** the bot answers differently depending on what the friend says.
- **Steps:** "You like coffee: true" sounds robotic → `if` / `else` → comparison operators (`>=` etc.) for "can you vote?" → `else if` for cheap / fair / expensive → `&&`, `||`, `!` → worked solution: JavaBot with different conversations.
- **Examples:** `Coffee1.java`, `Coffee2.java`, `Vote.java`, `Price.java`, `CoffeeDate.java`, `ChatBot.java`.

### Lesson 7: Loops ✅
Folder: [lesson-07-loops](lesson-07-loops/lesson.md)
- **Goal:** let the bot repeat things without repeating lines of code.
- **Steps:** FoodBot's repeated "Number 1? / 2? / 3?" lines → `for` loop counting 1 to 5 → `for` over the array with `foods.length` → `while` loop chatting until the friend types bye (`.equals`, `!`) → worked solution: JavaBot that asks how many foods, then chats until bye.
- **Examples:** `Foods1.java`, `Count.java`, `Foods2.java`, `Chat.java`, `ChatBot.java`.

### Lesson 8: Functions ✅
Folder: [lesson-08-functions](lesson-08-functions/lesson.md)
- **Goal:** make JavaBot's code easier to read and stop repeating lines.
- **Steps:** JavaBot's long `main` → split into `welcome()`, `askFoods()`, `readBackFoods()`, `chat()` (shared variables at the top) → three near-identical reply functions → one `botSays(String text)` with a parameter → two parameters with `printFood(int number, String food)` → worked solution: JavaBot rebuilt from functions.
- **Examples:** `ChatBot1.java` to `ChatBot3.java`, `Replies1.java`, `Replies2.java`, `FoodList.java`.

### Lesson 9: Functions that give back a result ✅
Folder: [lesson-09-return-values](lesson-09-return-values/lesson.md)
- **Goal:** let functions calculate and return results, keeping the logic in pure functions.
- **Steps:** a function that only prints (can't reuse the number) → `return` → pure functions (same input, same output, no printing or shared papers) → passing one function's result into another → built-in functions (`Math.max`, `Math.round`, `trim`, `length`, `toUpperCase`, ...) → worked solution: JavaBot whose thinking is all pure functions, with `main` doing the asking and printing.
- **Examples:** `Age1.java`, `Age2.java`, `Pure.java`, `Compose.java`, `BuiltIns.java`, `ChatBot.java`.

### Lesson 10: Grouping data with records ✅
Folder: [lesson-10-records](lesson-10-records/lesson.md)
- **Goal:** keep everything about one friend together, with the functions that work on it.
- **Steps:** loose `name1`, `age1`, `food1`, `name2`... papers → `record Friend(String name, int age, String food)` as an index card → cards can't be changed, so `birthday()` returns a new card → move `canVote()`, `describe()` and `birthday()` inside the record → worked solution: JavaBot meeting several friends, stored in a `Friend[]`.
- **Examples:** `Friends1.java`, `Friends2.java`, `Birthday.java`, `Friends3.java`, `ChatBot.java`.

---

## Module 2: Working with data

### Lesson 11: Arithmetic and operators
- **Goal:** make the computer calculate.
- **Topics:** `+ - * / %`; order of operations and brackets; integer division (`7 / 2` is `3`); the remainder operator `%` and what it is useful for (even/odd, splitting minutes into hours); `+=`, `-=`, `++`, `--`.
- **Examples:** a shopping-bill calculator; convert total minutes into hours and minutes; check whether a number is even.

### Lesson 12: Converting between types
- **Goal:** move values safely between types.
- **Topics:** automatic widening (`int` to `double`); casting (`(int) 3.9`); losing information when casting; turning text into numbers (`Integer.parseInt`, `Double.parseDouble`) and numbers into text.
- **Examples:** average of three whole numbers done wrong, then right; temperature converter Celsius to Fahrenheit.

### Lesson 13: Working with text (Strings)
- **Goal:** build and inspect text.
- **Topics:** joining strings with `+`; `length()`, `toUpperCase()`, `charAt()`, `substring()`, `indexOf()`; escape sequences (`\n`, `\t`, `\"`); comparing strings with `equals`, and why `==` is a trap.
- **Examples:** make initials from a full name; print a neat receipt with tabs.

### Lesson 14: More about user input
- **Goal:** build on `IO.readln` from Lesson 3 to write programs that ask several questions and calculate with the answers.
- **Topics:** turning text into numbers (`Integer.parseInt`, `Double.parseDouble`); what happens when the user types the wrong thing.
- **Examples:** an age-in-days calculator; a tip calculator; a short quiz.

---

## Module 3: Making decisions

### Lesson 15: Thinking in steps (algorithms and pseudocode)
- **Goal:** plan a program in plain words before writing code.
- **Topics:** what an algorithm is (a recipe); writing pseudocode; drawing a simple flowchart; tracing a program by hand with a table of variable values ("being the computer").
- **Examples:** written plans for making tea, finding the bigger of two numbers, and deciding whether to take an umbrella. No Java, only logic.

### Lesson 16: switch
- **Goal:** choose between many fixed options neatly.
- **Topics:** `switch` with arrow cases (`case 1 ->`); `default`; when to use `switch` instead of `if-else`.
- **Examples:** day number to day name; a text menu for a calculator.

---

## Module 4: More practice with loops

### Lesson 17: Loop patterns and nested loops
- **Goal:** recognise the common jobs loops do.
- **Topics:** counter, accumulator (running total), finding the biggest/smallest; `break` and `continue`; a loop inside a loop.
- **Examples:** average of numbers the user types until they enter 0; star patterns (square, triangle); a full times-table grid.

---

## Module 5: Lists of data

### Lesson 18: Classic array problems
- **Goal:** solve standard problems that every programmer meets.
- **Topics:** total and average; find max and min; search for a value (linear search); count how many match; a simple sort (bubble sort) traced by hand.
- **Examples:** exam score statistics; "is this name on the guest list?"

### Lesson 19: ArrayList (lists that grow)
- **Goal:** use a list whose size can change.
- **Topics:** `ArrayList`; `add`, `get`, `set`, `remove`, `size`; why arrays have a fixed size and lists do not.
- **Examples:** a shopping list program with add, remove and show.

---

## Module 6: Organising code with methods

### Lesson 20: Scope and tracing method calls
- **Goal:** know where a variable "lives" and follow the program as it jumps between methods.
- **Topics:** local variables; variables inside blocks and loops; tracing calls step by step; (optional) a first look at recursion with countdown and factorial.
- **Examples:** a program with the same variable name in two methods; factorial with a loop and with recursion.

---

## Module 7: More with records

### Lesson 21: Records working together
- **Goal:** build a program from records that hold other records.
- **Topics:** a record holding an array of other records; functions that return a new record instead of changing the old one.
- **Examples:** a `Party` record holding an array of `Friend` records, with `oldest()` and `describe()`.

---

## Module 8: When things go wrong

### Lesson 22: Reading errors and debugging
- **Goal:** fix programs calmly and on purpose.
- **Topics:** compile errors vs run-time errors vs logic errors; reading a stack trace; debugging with print statements; using the VS Code debugger (breakpoints, stepping, watching variables).
- **Examples:** a set of broken programs to fix, one per kind of error.

### Lesson 23: Handling errors with try/catch
- **Goal:** keep a program running when the user does something unexpected.
- **Topics:** exceptions; `try`, `catch`; validating input in a loop.
- **Examples:** a number reader that keeps asking until it gets a real number.

---

## Module 9: Final projects

Pick one or more. Each project lists the lessons it relies on.

1. **Number guessing game** (Lessons 6, 7, 14): the computer picks a number, the player guesses, the program says "higher" or "lower" and counts guesses.
2. **Grade book** (Lessons 5, 7, 9, 18): enter student scores, show average, highest, lowest and letter grades.
3. **To-do list** (Lessons 8, 16, 19): a menu-driven list with add, complete, remove and show.
4. **Simple bank** (Lessons 10, 21 to 23): an `Account` record where deposit and withdraw return a new account, refusing bad input.

---

## Suggested pacing

| Week | Lessons |
|------|---------|
| 1 | 1 to 10 |
| 2 | 11 to 14 |
| 3 | 15 to 17 |
| 4 | 18 to 20 |
| 5 | 21, 22, 23 and a final project |

---

## Saved for the intermediate course

Kept out of this beginner course on purpose: classes with data that can change, constructors and `this`, `private` with getters and setters, inheritance, lambdas, and `filter` / `map` / `reduce` on lists.
