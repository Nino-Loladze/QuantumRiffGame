# Quantum Rock Riff Rescue 🎸🔬

**Quantum Rock Riff Rescue** is an original 2D game concept developed in Java that merges musical themes with quantum mechanics logic. Players take on the role of **Dr. Electra** to navigate randomized mazes, collect riff fragments, and stabilize a "Superposition Sequencer".

---

## 🌟 The Concept
This game was designed as a creative exploration of state management and procedural generation. You play as Dr. Electra, navigating a quantum field to rescue legendary rock riffs.

### Core Mechanics
- **Superposition Logic**: Riff fragments (LZ, BS, BC, TS) remain in an "unobserved" state (marked as "?") until the player interacts with them.  
- **Entanglement Stabilization**: To clear a level, the player must collect three unique states.  
- **Field Collapse**: Collecting duplicate states or colliding with the Noise Demon causes a field collapse, resulting in a loss of life.  

---

## 🛠️ Technical Implementation

### 1. Procedural Maze Generation
- Uses a **Recursive Backtracking algorithm** to generate dynamic levels.  
- Initializes a grid of walls and uses randomized path-carving to ensure every playthrough is unique.  
- Safe tiles are dynamically calculated so that the player, demon, and fragments never overlap at the start.  

### 2. Full-Stack Data Management
- Persistent high-score system implemented with **MySQL** and **JDBC**.  
- **Relational Schema**: Stores player names, levels solved, and total time.  
- **SQL Optimization**: `getTopScores` method retrieves the top 10 players sorted by performance metrics (Levels Solved descending, Time Elapsed ascending).  
- **Security**: Uses `PreparedStatement` to prevent SQL injection.  

### 3. Object-Oriented Architecture
- **Abstraction**: Base `GameEntity` class manages shared properties like coordinates and collision detection.  
- **Inheritance**: `DrElectra`, `NoiseDemon`, and `RiffFragment` classes extend the base entity to implement unique rendering and movement logic.  
- **State Control**: Java **Enums** for `RiffState` ensure type-safe game logic.  

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 17+  
- MySQL Server  
- MySQL Connector/J (JDBC Driver)  

### Database Setup
Ensure you have a MySQL schema named `gamingschema`. The application will automatically attempt to create the `HighScores` table upon first run.

```sql
CREATE DATABASE gamingschema;
USE gamingschema;

CREATE TABLE HighScores (
    PlayerName VARCHAR(255) NOT NULL,
    LevelsSolved INT NOT NULL,
    TimeElapsed DOUBLE NOT NULL
);