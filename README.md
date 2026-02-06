
---

## 🚀 Use Case Breakdown

### ✅ UC1: Game Initialization
- Generates random target number within range
- Initializes max attempts and hint counter
- Displays welcome message and game rules  
  **Focus:** Random, constants, constructor, encapsulation

---

### ✅ UC2: User Guess Submission
- Accepts user input using Scanner
- Compares guess with target
- Tracks attempts
- Displays feedback (Higher / Lower / Correct)  
  **Focus:** Loops, if-else, method invocation

---

### ✅ UC3: Hint Generation
- Generates hints after wrong guesses
- Limits hints
- Hints include even/odd, range, divisibility  
  **Focus:** Conditional logic, modulus, abstraction

---

### ✅ UC4: Error Handling & Validation
- Handles non-numeric inputs safely
- Prevents out-of-range guesses
- Uses custom exception for validation
- Prevents crashes and improves UX  
  **Focus:** try-catch, custom exception, fail-safe input

---

### ✅ UC5: Game Result Storage (File)
- Stores game result (player name, attempts, win/loss)
- Saves to file using BufferedWriter
- Reads and displays previous game results  
  **Focus:** File I/O, persistence, real-world data handling

---

### ✅ UC6: Game Restart & Exit
- Allows player to restart the game
- Resets variables and generates new random number
- Exits gracefully
- Closes resources properly  
  **Focus:** loop control, lifecycle handling, cleanup

---

## 🌿 GitFlow Branching Strategy
This project is implemented using **GitFlow**, where each use case is maintained in its own branch.

### Branch Rules:
- `main` → contains only `README.md`
- `develop` → contains only skeleton project structure
- `feature/*` → each UC is implemented in its own feature branch

### Feature Branches:
- `feature/uc1-game-initialization`
- `feature/uc2-user-guess-submission`
- `feature/uc3-hint-generation`
- `feature/uc4-error-handling-validation`
- `feature/uc5-game-result-storage`
- `feature/uc6-restart-exit`

---

## 🧠 Core Java Concepts Demonstrated
- Encapsulation
- Abstraction
- Modularity
- Reusability
- Clean separation of concerns
- Exception-driven validation
- File persistence (real-world feature)

---

## 📈 Learning Outcomes
- Strong understanding of Java fundamentals
- Building interactive console applications
- Writing reusable and modular code
- Handling user input safely
- Implementing persistence using file storage
- Using GitFlow professionally in a UC-based project
- Interview-ready Java mini project

---

## 👨‍💻 Author
**Stalin**
