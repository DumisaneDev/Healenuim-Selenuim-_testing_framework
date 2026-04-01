# ✨ Healenium Demo: The "Self-Healing" Test Automation 🛠️

[![Selenium](https://img.shields.io/badge/Selenium-4.x-green.svg)](https://www.selenium.dev/)
[![Healenium](https://img.shields.io/badge/Healenium-3.5.0-blue.svg)](https://healenium.io/)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.x-orange.svg)](https://cucumber.io/)
[![Java](https://img.shields.io/badge/Java-17-red.svg)](https://www.oracle.com/java/)

## 📖 Introduction
Welcome to the **Healenium Demo Project**! This project is a proof-of-concept for **Self-Healing Test Automation**. 

In modern web development, UI elements change constantly. A simple ID change or a CSS tweak can break an entire automation suite, leading to the dreaded "maintenance nightmare." This project demonstrates how **Healenium** acts as a middleman for Selenium, automatically finding updated locators when the original ones "break," ensuring your CI/CD pipeline stays green.

## 🚀 Technologies
- **Language:** Java 17
- **Automation:** Selenium WebDriver
- **Self-Healing:** Healenium (Backend + Proxy)
- **BDD Framework:** Cucumber (Gherkin)
- **Containerization:** Docker & Docker Compose
- **Build Tool:** Maven
- **Database:** PostgreSQL (for storing healed locators)

## 🧠 The Journey: A Developer's Epiphany
**The Problem:** It was 4:55 PM on a Friday. I had just finished a "bulletproof" test suite. Suddenly, the frontend team pushed a minor UI update. *Boom.* 40% of my tests failed because a developer changed `id="submit_btn"` to `id="btn_submit_v2"`. 

**The Insight:** Why should a robot be defeated by a name change? If a human can look at a page and say, *"Oh, that's still the same button, it just has a different ID,"* why can't our automation?

**The Why:** This project was born out of a desire to move away from "fragile" automation and toward "resilient" engineering. I wanted to build a system that spends less time complaining about minor changes and more time actually validating business logic. 

## 🛠️ Project Setup

### Prerequisites
- **Docker Desktop** (essential for the Healenium backend)
- **Java 17 JDK**
- **Maven**

### 1. Launch the Healenium Backend
Healenium requires a backend and a database to store its "learning" data.
```bash
docker-compose up -d
```
*This starts the Healenium service on `localhost:7878` and a PostgreSQL DB.*

### 2. Configure Your Browser
The project is configured via `src/test/resources/Config/config.properties`. You can choose between `chrome`, `firefox`, or `edge`.

### 3. Run the Tests
You can run the tests via Maven:
```bash
mvn test
```

## 🎥 Video Demo Session
> [!TIP]
> **Watch the Magic Happen!**
> [Insert Link to your Video/Loom/YouTube here]
> *In this demo, I manually trigger an ID change on the page, and you'll see Selenium hesitate for a second, "heal" the locator, and successfully click the button anyway!*

---

## 📂 Project Structure
- `index.html`: A local test page with a "Break ID" feature.
- `src/main/java`: Contains Page Objects and the Dynamic Path resolver.
- `src/test/resources/features`: Gherkin scenarios describing the healing behavior.
- `db/`: SQL scripts for initializing the healing database.

---
*Created with ✨ by [Dumisane Mbhele]*
