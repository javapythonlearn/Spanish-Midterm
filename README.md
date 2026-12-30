NOTE: You must have java downloaded before using this code.

## Features

- **450 Spanish review questions** across 9 categories.
- **XP system:** Earn 10 XP for every correct answer.
- **Multiple study categories:** Choose the topic you want to practice.
- **Customizable questions:** Add your own questions and answers by editing `questions.txt`. You can create new questions or expand existing categories without changing the Java code.
- **External question database:** Questions are stored in `questions.txt`, separate from the Java code.
- **Instant feedback:** Find out whether your answer is correct and see the correct answer when you make a mistake.

## Adding Your Own Questions

You can easily add more questions by opening `questions.txt`.

Each question follows this format:

```text
Category|Question|Answer
```

For example:

```text
Present|Conjugate hablar for yo|hablo
Present|Conjugate tener for nosotros|tenemos
```

**Important rules:**
- The category must match one of the categories already defined in the Java program.
- Separate the category, question, and answer with `|`.
- Put each question on its own line.
- Don't put extra `|` characters inside a question or answer.

This lets you customize Español Quest for different tests, classes, or subjects!
