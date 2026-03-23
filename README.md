# Pen - Low Level Design

A Java-based Low Level Design (LLD) implementation of a **Pen system** demonstrating the use of **Strategy** and **Factory** design patterns.

## UML Diagram

![UML Class Diagram](UML.png)

## Design Patterns Used

### 1. Strategy Pattern
The open/close mechanism of a pen varies — some pens have a **cap** while others use a **click** mechanism. The `OpenCloseStrategy` interface abstracts this behavior, allowing different pen types to use different strategies without modifying the `Pen` class itself.

- **`OpenCloseStrategy`** — Interface defining `open()` and `close()` methods.
- **`CapPenStrategy`** — Implements the cap-based open/close mechanism.
- **`ClickPenStrategy`** — Implements the click-based open/close mechanism.

### 2. Factory Pattern
The `PenFactory` centralizes pen creation logic, producing the correct `Pen` subclass and assigning the appropriate `OpenCloseStrategy` based on input parameters.

- **`PenFactory.createPen(type, inkColour, capType)`** — Creates a pen of the specified type with the given ink colour and cap strategy.

## Project Structure

```
src/main/java/org/example/
├── Main.java                        # Entry point with demo usage
├── factory/
│   └── PenFactory.java              # Factory for creating Pen instances
├── model/
│   ├── Pen.java                     # Abstract base class
│   ├── GelPen.java                  # Gel pen variant
│   ├── BallPointPen.java            # Ball point pen variant
│   └── InkPen.java                  # Ink pen variant
└── strategy/
    ├── OpenCloseStrategy.java       # Strategy interface
    ├── CapPenStrategy.java          # Cap-based strategy
    └── ClickPenStrategy.java        # Click-based strategy
```

## Class Overview

| Class | Type | Description |
|---|---|---|
| `Pen` | Abstract Class | Base class with fields for type, colour, ink level, open state, and an `OpenCloseStrategy`. Provides `start()`, `write()`, `close()`, and `refill()` methods. |
| `GelPen` | Concrete Class | Extends `Pen` — represents a gel pen. |
| `BallPointPen` | Concrete Class | Extends `Pen` — represents a ball point pen. |
| `InkPen` | Concrete Class | Extends `Pen` — represents an ink/fountain pen. |
| `OpenCloseStrategy` | Interface | Defines the contract for open/close behavior. |
| `CapPenStrategy` | Concrete Strategy | Cap-based open/close implementation. |
| `ClickPenStrategy` | Concrete Strategy | Click-based open/close implementation. |
| `PenFactory` | Factory | Creates `Pen` instances with the correct strategy based on type and cap configuration. |

## How It Works

1. **Create a pen** via `PenFactory.createPen(type, inkColour, capType)`.
2. **Start** the pen using `pen.start()` — delegates to the assigned `OpenCloseStrategy`.
3. **Write** using `pen.write(text)` — only works if the pen is open and has ink.
4. **Refill** using `pen.refill(colour)` — resets ink level to 100.
5. **Close** the pen using `pen.close()` — delegates to the strategy.

## Sample Interaction

```
=== BallPoint Pen (Click) ===
Pen is ready to write.
gel pen wrote: Hello, World!
Pen is closed now.

=== Gel Pen (Cap) ===
Pen is ready to write.
gel pen wrote: Writing using Gel Pen.
Refilled gel pen with Red ink fully.
gel pen wrote: Writing after refill.
Pen is closed now.

=== Ink Pen (Cap) ===
Pen is ready to write.
gel pen wrote: Writing using Ink Pen.
Refilled gel pen with Green ink fully.
gel pen wrote: Writing after cartridge replacement.
Pen is closed now.
```

## How to Run

### Prerequisites
- Java 22+
- Maven

### Steps

```bash
# Clone the repository
git clone <repository-url>
cd Pen

# Compile the project
mvn compile

# Run the application
mvn exec:java -Dexec.mainClass="org.example.Main"
```


## Tech Stack

- **Language:** Java 22
- **Build Tool:** Maven
