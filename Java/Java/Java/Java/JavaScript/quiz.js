
const readline = require("readline");

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

const questions = [
    {
        question: "Which language supports OOPS?",
        options: ["HTML", "Java", "CSS", "SQL"],
        answer: 2
    },
    {
        question: "Which keyword is used for inheritance in Java?",
        options: ["this", "static", "extends", "final"],
        answer: 3
    },
    {
        question: "Which concept hides data?",
        options: ["Encapsulation", "Loop", "Array", "Method"],
        answer: 1
    }
];

let score = 0;
let index = 0;

function startQuiz() {
    console.log("\n===== JAVASCRIPT ONLINE QUIZ =====");
    askQuestion();
}

function askQuestion() {
    if (index === questions.length) {
        console.log("\n===== QUIZ RESULT =====");
        console.log("Score: " + score + "/" + questions.length);
        console.log("Percentage: " +
            (score / questions.length * 100) + "%");
        rl.close();
        return;
    }

    const q = questions[index];

    console.log("\n" + (index + 1) + ". " + q.question);

    q.options.forEach((option, i) => {
        console.log((i + 1) + ". " + option);
    });

    rl.question("Enter your answer (1-4): ", (input) => {
        const answer = Number(input);

        if (Number.isInteger(answer) && answer >= 1 && answer <= 4) {
            if (answer === q.answer) {
                console.log("Correct Answer!");
                score++;
            } else {
                console.log("Wrong Answer!");
            }

            index++;
        } else {
            console.log("Invalid input! Try again.");
        }

        askQuestion();
    });
}

startQuiz();
