# Marvel Trivia Quiz (Java)

A small console quiz that tests whether you know the real names of Marvel heroes.

## Features

- 4 multiple-choice questions: Iron Man, Captain America, Hulk and Spider-Man
- Instant feedback, with the correct answer shown after a wrong one
- Final score out of 4 with a matching message

## Requirements

Java JDK 8 or later.

## How to run

```bash
javac QUIZ1.java
java quiz1
```

Answer each question by typing a number from 1 to 4, then press Enter.

## Example

```
WELCOME TO THE MARVEL TRIVIA QUIZ

Question 1: What is the real name of Iron Man?
1. Tony Stark
2. Steve Rogers
3. Bruce Banner
4. Peter Parker
1
Correct!
```

## Possible improvements

- Handle non-numeric input, which currently stops the program with an error
- Store the questions in an array instead of a `switch`
- Shuffle the questions and answer options
