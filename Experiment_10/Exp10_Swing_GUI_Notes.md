# Experiment 10 — Swing GUI Applications | Notes

---

## What is Java Swing?

Think of a Java GUI program like **staging a theatrical play**:
- **`JFrame`** = the stage. It holds the curtains, actors, and scenery.
- **Components (`JButton`, `JTextArea`)** = the actors on stage. They display content or react when prompted.
- **Layout Manager** = the stage director. Decides where each actor stands. If layout is `null` (Null layout), there is no director, and actors must stand exactly on coordinate marks written on the floor (`setBounds`).
- **Event Handling** = the script. When actor `JButton` is clicked, actor `ActionListener` responds with appropriate dialogue or action.

---

## AWT vs. Swing

| Aspect | Abstract Window Toolkit (AWT) | Swing |
|--------|--------------------------------|-------|
| **Implementation** | Heavyweight (uses native OS components) | Lightweight (drawn entirely using Java code) |
| **Platform Independence** | Platform-dependent | Platform-independent |
| **MVC Support** | Does not support Model-View-Controller | Supports Model-View-Controller architecture |
| **Speed** | Relies on OS peers, can feel slow/inconsistent | Generally faster, consistent rendering |
| **Package** | `java.awt` | `javax.swing` |

---

## Event Delegation Model

Java uses the **Delegation Event Model** to handle user interface interactions:

```text
┌─────────────────┐  Interaction  ┌─────────────┐  Dispatches  ┌──────────────────┐
│ User Click Event│ ─────────────>│ Event Source│ ────────────>│  Event Listener  │
│  (e.g. Mouse)   │               │  (JButton)  │              │ (ActionListener) │
└─────────────────┘               └─────────────┘              └────────┬─────────┘
                                                                        │ Executes
                                                                        ▼
                                                               ┌──────────────────┐
                                                               │ actionPerformed()│
                                                               └──────────────────┘
```

1. **Event Source:** The GUI component where the interaction occurs (e.g., `JButton`).
2. **Event Object:** Represents the state change (e.g., `ActionEvent`).
3. **Event Listener:** Interface registered with the source to receive notifications (e.g., implementing `ActionListener`).

---

## Layout Management

While setting layout to `null` is useful for simple pixel-perfect absolute placement, standard layout managers are preferred for resizable windows:
- **`BorderLayout`:** Arranges components in five regions (North, South, East, West, Center).
- **`FlowLayout`:** Places components in a row, wrapping to the next line when full.
- **`GridLayout`:** Positions components in a rectangular grid of equal cells.
- **`BoxLayout`:** Organises components either vertically or horizontally in a single row/column.
