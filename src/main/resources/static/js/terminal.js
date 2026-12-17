console.log("JavaScript carregado com sucesso!")

const terminalForm = document.getElementById("terminal-form");
const terminalInput = document.getElementById("terminal-input");
const terminalOutput = document.getElementById("terminal-output");
const terminalBody = document.querySelector(".terminal-body");

const commandHistory = [];

let historyIndex = 0;



const commands = {
    whoami: "Brayan Campos | Engenharia de Software | CEO da A.R.A",
    about: "Estudante de Engenharia de Software pela UNINTER e Técnico em Desenvolvimento de Sistemas.",
    skills: "Java, Python, Spring Boot, FastAPI, MySQL, React, Git, Docker",
    projects: "A.R.A, GENESIS, FabLab, Portfólio Pessoal",
    experience: "Estágio de suporte de TI no Instituto Virtual Internacional de Mudanças Globais (IVIG-COPPE/UFRJ)",
    education: "Engenharia de Software - UNINTER",
    github: "https://github.com/devbrayan07",
    location: "Rio de Janeiro, Brasil"
}

const availableCommands = ["help", "clear", ...Object.keys(commands)];


function scrollToBottom(scrollTop, scrollHeight) {
    terminalBody.scrollTop = terminalBody.scrollHeight;
}



function printOutput(text) {
    const line = document.createElement("p");

    line.textContent = text;
    line.classList.add("terminal-line");
    terminalOutput.appendChild(line);


}

terminalForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const command = terminalInput.value.trim().toLowerCase();


    terminalInput.value = "";


    if (command === "") {
        return;
    }

    commandHistory.push(command);
    historyIndex = commandHistory.length;



    printOutput(`brayan@portfolio:~$ ${command}`)


    if (command === "help") {
        printOutput("Comandos disponíveis: help, clear", availableCommands.join(", "));
    } else if (Object.hasOwn(commands, command)) {
        printOutput(commands[command]);
    } else if (command === "clear") {
        terminalOutput.textContent = "";

    } else {
        printOutput("Comando não encontrado. Digite 'help'");
    }

    scrollToBottom();
});



terminalInput.addEventListener("keydown", function (event) {
    if (event.key === "ArrowUp") {
        event.preventDefault();
        if (historyIndex > 0){
            historyIndex -= 1;
            terminalInput.value = commandHistory[historyIndex] ?? "";
        }

    } else if (event.key === "ArrowDown") {
        event.preventDefault();
        if (historyIndex < commandHistory.length) {
            historyIndex += 1;
            terminalInput.value = commandHistory[historyIndex] ?? "";
        }
    } else if (event.key === "Tab" && !event.shiftKey) {
        const currentInput = terminalInput.value.trim().toLowerCase();

        const matches = availableCommands.filter(cmd => cmd.startsWith(currentInput));

        if (currentInput !== "" && matches.length === 1 && matches[0] !== currentInput) {
            event.preventDefault();
            terminalInput.value = matches[0];
        }
    }
})
