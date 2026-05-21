const sendButton = document.getElementById("sendButton");

const userInput = document.getElementById("userInput");

const chatArea = document.getElementById("chatArea");


sendButton.addEventListener("click", sendMessage);

userInput.addEventListener("keypress", function(event){

    if(event.key === "Enter"){
        sendMessage();
    }
});


function sendMessage(){

    const message = userInput.value.trim();

    if(message === ""){
        return;
    }

    // USER MESSAGE
    const userMessage = document.createElement("div");

    userMessage.classList.add("message");
    userMessage.classList.add("user-message");

    userMessage.textContent = "User: " + message;

    chatArea.appendChild(userMessage);


    // BOT RESPONSE
    const botMessage = document.createElement("div");

    botMessage.classList.add("message");
    botMessage.classList.add("bot-message");

    /*botMessage.textContent = getBotResponse(message);*/
    getBotResponse(message)


.then(response => {

    /*botMessage.textContent = response;*/

    botMessage.innerHTML = formatBotResponse(response);

    chatArea.appendChild(botMessage);

    chatArea.scrollTop =
        chatArea.scrollHeight;
});
    /*botMessage.textContent = getBotResponse(message);*/

    /*chatArea.appendChild(botMessage);*/


    // CLEAR INPUT
    userInput.value = "";

    // AUTO SCROLL
    chatArea.scrollTop = chatArea.scrollHeight;
}
 

/*
function getBotResponse(message){

    const text = message.toLowerCase();

    if(text.includes("hello") || text.includes("hi")){
        return "Bot: Hello! Nice to meet you.";
    }

    else if(text.includes("java")){
        return "Bot: Java is an object-oriented programming language.";
    }

    else if(text.includes("oop")){
        return "Bot: OOP means Object-Oriented Programming.";
    }

    else if(text.includes("bye")){
        return "Bot: Goodbye!";
    }

    else{
        return "Bot: Sorry, I do not understand that yet.";
    }
}
    */
async function getBotResponse(message){

    const response = await fetch(
        "http://localhost:8080/chat?message="
        + encodeURIComponent(message)
    );

    const data = await response.text();

    return "Bot: " + data;
}
function formatBotResponse(text){

    const words = text.split(" ");

    let formattedText = "";

    for(let i = 0; i < words.length; i++){

        formattedText += words[i] + " ";

        if((i + 1) % 8 === 0){
            formattedText += "<br>";
        }
    }

    return formattedText;
}