# 🤖 AI Selenium Reporter (Conversational Test Analytics Framework)

An AI-powered Selenium + TestNG reporting framework that allows users to interact with test execution results using natural language queries like:

- show failed tests
- top 5 slowest tests
- generate execution summary
- why login test failed
- module-wise failure summary

Instead of static reports, this framework provides conversational test analytics using AI.

---

# 🚀 Features

✅ Selenium + TestNG automation framework  
✅ JSON-based execution result storage  
✅ Spring Boot backend API  
✅ Interactive chat UI dashboard  
✅ AI-powered report insights (Ollama supported – free local AI)  
✅ Failure detection & execution summary generation  
✅ Modern chat-style reporting interface  

---

# 🧠 Architecture

Selenium Tests  
↓  
TestNG Listener  
↓  
JSON Result Storage (test-results.json)  
↓  
Spring Boot REST API  
↓  
AI Query Processor  
↓  
Chat UI Dashboard  

---

# 📁 Project Structure

```
ai-selenium-reporter
│
├── src/main/java/com/ai/reporter
│   ├── Application.java
│   ├── ai
│   │   ├── AIClient.java
│   │   └── QueryProcessor.java
│   ├── api
│   │   └── ChatController.java
│   └── report
│       ├── ResultWriter.java
│       └── JsonAnalyzer.java
│
├── src/test/java/com/ai/reporter
│   ├── base
│   │   └── BaseTest.java
│   ├── listeners
│   │   └── TestResultListener.java
│   └── tests
│       └── LoginTest.java
│
└── src/main/resources/static
    └── index.html
```

---

# ⚙️ Prerequisites

Install the following:

- Java 17+
- Maven
- Eclipse / IntelliJ
- Chrome Browser
- ChromeDriver
- Ollama (for free local AI)

Download Ollama:

https://ollama.com

Run:

```
ollama run llama3
```

---

# ▶️ How To Run The Project

### Step 1 — Run Selenium Tests

Run:

```
LoginTest.java
Run As → TestNG Test
```

This generates:

```
test-results.json
```

---

### Step 2 — Start Spring Boot Server

Run:

```
Application.java
Run As → Java Application
```

Server starts at:

```
http://localhost:9090/index.html
```

---

### Step 3 — Open Chat UI

Open browser:

```
http://localhost:9090/index.html
```

Ask queries like:

```
show failed tests
top 5 slowest tests
generate summary
```

---

# 🧪 Example Output

Example response:

```
[
 {testName=loginTest1, status=FAIL, duration=2100}
]
```

---

# 🧠 Example AI Queries Supported

```
show failed tests
top 5 slowest tests
generate summary
why login test failed
module-wise failure summary
```

---

# 📊 JSON Result Example

```
[
 {
  "testName":"loginTest",
  "status":"PASS",
  "duration":1800
 },
 {
  "testName":"loginTest1",
  "status":"FAIL",
  "duration":2400
 }
]
```

---

# 🔧 Configuration

Change server port:

```
src/main/resources/application.properties
```

Add:

```
server.port=9090
```

---

# 🆓 Free AI Mode (Recommended)

This project supports **local AI execution using Ollama**

Run:

```
ollama run llama3
```

No API key required.

---

# 📈 Future Enhancements

Planned upgrades:

- Failure root-cause detection
- Exception clustering analytics
- Flaky test detection
- Execution trend dashboard
- Chart-based reporting
- CI/CD integration (Jenkins)
- Slack notifications
- HTML report export

---

# 👨‍💻 Author

Built as an AI-powered Selenium reporting framework for modern SDET workflows.

# AI-Selenium-Reporter