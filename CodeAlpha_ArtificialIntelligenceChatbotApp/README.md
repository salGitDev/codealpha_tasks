# TASK 3: Artificial Intelligence Chatbot

## Project Name
Artificial Intelligence Chatbot Application

## Student Name
Ibrahim Salieu Kamara 🌍
 
---

# Table of Contents

1. Project Overview  
2. Problem Statement  
3. Hardware and Software Requirements  
4. Technologies Used  
5. Libraries and Dependencies  
6. Project Directory Structure  
7. System Design  
8. Wireframe Design  
9. Frontend Development  
10. Backend Development  
11. NLP Processing  
12. Search Keywords and Intent Matching  
13. JSON Data Handling  
14. Application Workflow  
15. Features Implemented  
16. Conclusion  

---

# 1. Project Overview

The Artificial Intelligence Chatbot Application is a Java-based web chatbot
designed to simulate interactive communication between users and an AI assistant.

The chatbot uses:
- Rule-based Natural Language Processing (NLP)
- Java backend processing
- HTML, CSS, and JavaScript frontend interface
- JSON-based response management

The application allows users to:
- Send messages through a web interface
- Receive intelligent chatbot responses
- Interact with a rule-based conversational AI system
- Experience real-time frontend and backend communication

---

# 2. Problem Statement

Modern applications require intelligent conversational systems
to improve user interaction and automate responses.

The project aims to:
- Simulate human-like chatbot communication
- Process user input using NLP techniques
- Generate responses using rule-based AI logic
- Integrate frontend and backend communication
- Demonstrate Java backend web development

The chatbot also serves as an educational demonstration of:
- Artificial Intelligence concepts
- Natural Language Processing
- Web-based application architecture
- Object-Oriented Programming principles

---

# 3. Hardware and Software Requirements

## Hardware Requirements

- Minimum 512 MB RAM
- Dual-core processor recommended
- 1 GB available storage
- Internet browser for frontend testing

---

## Software Requirements

- Java JDK 19 installed
- Visual Studio Code
- Live Server Extension
- Git Bash Terminal
- Modern Web Browser

---

# 4. Technologies Used

## Frontend Technologies

- HTML5
- CSS3
- JavaScript

---

## Backend Technologies

- Java
- Java HTTP Server

---

## AI and NLP Techniques

- Rule-based chatbot logic
- Text normalization
- Regex text preprocessing
- Keyword matching
- Intent detection

---

# 5. Libraries and Dependencies

## Gson Library

```text
gson-2.8.6.jar
```

Purpose:
- Parse JSON chatbot response data
- Convert JSON data into Java objects

---

# 6. Project Directory Structure

```text
ArtificialIntelligenceChatbotApp
│
├── lib
│     gson-2.8.6.jar
│
├── data
│     responses.json
│
├── src
│     Main.java
│     ChatbotEngine.java
│     NLPProcessor.java
│     ResponseManager.java
│
├── web
│     index.html
│     style.css
│     script.js
```

---

# 7. System Design

The chatbot application follows a frontend-backend architecture.

## Frontend

Responsible for:
- User interface
- Chat display
- User input handling
- Sending requests to backend

---

## Backend

Responsible for:
- Processing user messages
- NLP preprocessing
- Rule-based response generation
- Returning chatbot responses

---

## Data Layer

Responsible for:
- Storing chatbot training responses
- Managing JSON response data

---

# 8. Wireframe Design

## Header Section

Contains:
- Project logo
- Application title

---

## Chat Area

Displays:
- User messages
- Bot responses

---

## Input Section

Contains:
- Message input field
- Send button

---

# 9. Frontend Development

## index.html

Purpose:
- Creates chatbot page structure
- Defines chat container layout
- Holds input and message sections

Features:
- Header section
- Chat message area
- Input field
- Send button

---

## style.css

Purpose:
- Styles chatbot interface
- Improves visual appearance

Features:
- Responsive layout
- Rounded chat bubbles
- Custom colors
- Styled buttons
- Typography formatting

---

## script.js

Purpose:
- Handles frontend chatbot interaction

Responsibilities:
- Send messages
- Display user messages
- Connect frontend to Java backend
- Display bot responses
- Auto-scroll chat area
- Format chatbot messages

---

# 10. Backend Development

## Main.java

Purpose:
- Starts Java HTTP server
- Handles frontend requests

Responsibilities:
- Create local server
- Listen on port 8080
- Receive chatbot requests
- Return chatbot responses

---

## ChatbotEngine.java

Purpose:
- Core chatbot processing engine

Responsibilities:
- Receive processed messages
- Detect user intent
- Generate appropriate responses

Example:
- hello
- java
- oop
- ai
- bye
- hmm

---

## NLPProcessor.java

Purpose:
- Perform NLP preprocessing

Techniques Used:
- Lowercase conversion
- Regex text cleaning
- Input normalization

Example:

```java
text = text.toLowerCase();

text = text.replaceAll(
    "[^a-zA-Z0-9 ]",
    ""
);
```

This removes:
- punctuation
- symbols
- unnecessary characters

while preserving:
- letters
- numbers
- spaces

---

## ResponseManager.java

Purpose:
- Load chatbot responses from JSON

Responsibilities:
- Read JSON data
- Parse responses using Gson
- Return chatbot replies

---

# 11. NLP Processing

The chatbot uses beginner-level Natural Language Processing techniques.

## Techniques Implemented

### Text Normalization

Converts all text into lowercase.

Example:

```text
HELLO → hello
```

---

### Regex Cleaning

Removes unnecessary symbols.

Example:

```text
"What is Java???" → "what is java"
```

---

### Keyword Detection

Checks if messages contain specific words.

Example:

```java
contains("java")
```

---

### Rule-Based Response Generation

Maps keywords to chatbot responses.

---

# 12. Search Keywords and Intent Matching

The chatbot uses keyword-based intent detection
to identify user requests and generate responses.

The NLP processor analyzes user messages after:
- lowercase conversion
- regex preprocessing
- punctuation removal

The chatbot then searches for matching keywords
inside the processed text.

---

## Supported Search Keywords

| User Keyword | Bot Intent |
|---|---|
| hello | Greeting |
| hi | Greeting |
| java | Java Programming |
| oop | Object-Oriented Programming |
| inheritance | OOP Concept |
| polymorphism | OOP Concept |
| encapsulation | OOP Concept |
| abstraction | OOP Concept |
| ai | Artificial Intelligence |
| machine learning | Machine Learning |
| bye | Farewell |

---

## Intent Detection Example

### User Input

```text
What is Java???
```

### NLP Processing

```text
what is java
```

### Keyword Detection

```java
contains("java")
```

### Bot Response

```text
Java is a platform-independent high-level,
object-oriented programming language used
to build web applications, mobile applications,
and enterprise software systems.
```

---

## Rule-Based Search Logic

The chatbot uses Java conditional logic
to search for keywords.

Example:

```java
if (processedMessage.contains("java")) {
    return responseManager.getResponse("java");
}
```

The system then retrieves the appropriate
response from the JSON data source.

---

## Advantages of Keyword Matching

- Simple implementation
- Fast response generation
- Lightweight NLP processing
- Beginner-friendly AI architecture
- Easy to extend with more intents

---

## Future Improvements

The chatbot can later support:
- Synonym matching
- Sentence similarity analysis
- Machine learning models
- Context-aware conversations
- Advanced NLP algorithms

---

# 13. JSON Data Handling

## responses.json

Stores chatbot training responses.

Example:

```json
{
  "hello": "Hello! Nice to meet you.",
  "java": "Java is a platform-independent high-level, object-oriented programming language used to build web applications, mobile applications, and enterprise software systems."
}
```

Benefits:
- Easy response management
- Cleaner backend code
- Dynamic chatbot training structure

---

# 14. Application Workflow

## Step 1

User enters message in frontend.

↓

## Step 2

JavaScript sends request to Java backend.

↓

## Step 3

Java backend receives message.

↓

## Step 4

NLPProcessor preprocesses text.

↓

## Step 5

ChatbotEngine detects keywords.

↓

## Step 6

ResponseManager retrieves response from JSON.

↓

## Step 7

Backend sends response to frontend.

↓

## Step 8

Frontend displays chatbot response.

---

# 15. Features Implemented

✅ Java-based chatbot backend

✅ Web frontend interface

✅ Rule-based AI chatbot logic

✅ NLP preprocessing

✅ JSON response management

✅ Frontend-backend communication

✅ Responsive chatbot UI

✅ Real-time message interaction

✅ Object-Oriented Programming structure

✅ HTTP server integration

---

# 16. Conclusion

The Artificial Intelligence Chatbot Application successfully demonstrates
the implementation of a beginner-level AI conversational system using Java.

The project combines:
- Web development
- Java backend programming
- NLP preprocessing
- Rule-based AI
- JSON data management
- Object-Oriented Programming

The chatbot architecture also provides a scalable foundation for future
improvements such as:
- Machine learning integration
- Database storage
- Advanced NLP processing
- API integration
- User authentication
- Cloud deployment

The project highlights how Java can be used effectively
to develop intelligent interactive systems with clean
frontend and backend separation.