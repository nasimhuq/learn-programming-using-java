# Lesson 1: Setting up your computer

## Goal

Install Java so your computer can run Java programs.

You need two things:

1. **Java (the JDK), version 25 or newer.** It reads your program and runs it.
2. **A text editor** to type your programs in. We suggest [Visual Studio Code](https://code.visualstudio.com). Don't use Word.

---

## Install Java

### Windows

1. Go to **https://adoptium.net** and download **Temurin 25 (LTS)**, the `.msi` file.
2. Run it. On the setup screen, make sure **Add to PATH** and **Set JAVA_HOME** are turned on.
3. Close any open terminal windows.

### macOS

1. Go to **https://adoptium.net** and download **Temurin 25 (LTS)**, the `.pkg` file.
   Apple chip (M1 and newer): **aarch64**. Intel Mac: **x64**.
2. Run it.

### Linux (Ubuntu)

```
sudo apt update
sudo apt install openjdk-25-jdk
```

---

## Open a terminal

- **Windows:** press the Windows key, type `cmd`, press Enter.
- **macOS:** press Cmd + Space, type `terminal`, press Enter.
- **Linux:** press Ctrl + Alt + T.

## Check it works

```
java -version
```

You should see a version number starting with **25** (or higher).

## Make a folder for your programs

```
cd Desktop
mkdir java-course
cd java-course
```

`cd` means "go into a folder". `mkdir` means "make a folder".

---

## If something goes wrong

| You see | Fix |
|---------|-----|
| `'java' is not recognized` (Windows) | Close and reopen the terminal. If it still happens, reinstall with **Add to PATH** turned on. |
| `Unable to locate a Java Runtime` (macOS) | Java isn't installed yet. Run the `.pkg` installer. |
| A version below 25 | An older Java is installed. Uninstall it, or install 25 and reopen the terminal. |

**Next:** [Lesson 2, Hello World](../lesson-02-hello-world/lesson.md)
