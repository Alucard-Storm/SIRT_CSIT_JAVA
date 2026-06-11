# Experiment 09 — Applets in Java | Notes

---

## Applet Life Cycle

Think of an Applet's execution like a **theatrical play**:
1. **Audition & Setup (`init()`)** = the actors are cast, costumes are made, and props are placed. This happens once.
2. **Curtain Up (`start()`)** = the play starts. The actors perform on stage. This happens when the page loads (or when the user returns to the tab).
3. **Stage Design (`paint()`)** = the background scenery and backdrops are painted. This is redraw activity.
4. **Curtain Down (`stop()`)** = the play is paused (the user switches tabs or minimizes the browser).
5. **Clean Stage (`destroy()`)** = the props are dismantled, and the theatre is closed. This happens once when the browser is closed.

---

## Life Cycle State Transition

```text
       Object Created
             │
             ▼
         ┌───────┐
         │ init()│  (Initialization - executes once)
         └───┬───┘
             ▼
         ┌───────┐ <───┐
         │start()│     │ (Called when page loads / returns)
         └───┬───┘     │
             ▼         │
         ┌───────┐     │
         │paint()│     │ (Draws components on screen)
         └───┬───┘     │
             ▼         │
         ┌───────┐     │
         │stop() ├─────┘ (Called when page is hidden / tab switched)
         └───┬───┘
             ▼
         ┌───────┐
         │destroy│  (Cleanup - executes once on exit)
         └───────┘
```

---

## Drawing Coordinates in AWT

When using `g.drawString("Hello, World!", x, y)`, the coordinates `x` and `y` represent pixel offsets starting from the top-left corner `(0,0)` of the applet area:

```text
(0,0) ─────────────────────────► Positive X axis
  │
  │     (20,20)
  │        • "Hello, World!"
  │
  ▼
Positive Y axis
```
- **X-coordinate (20):** Shifts the text 20 pixels to the right.
- **Y-coordinate (20):** Shifts the text baseline 20 pixels down.

---

## Quick Reference Table

| Lifecycle Method | Purpose | Invoked |
|------------------|---------|---------|
| `init()` | Initializes variables, loads resources | Once per lifecycle |
| `start()` | Starts execution of threads or animations | Each time the applet page is visited |
| `paint(Graphics g)`| Performs drawing operations | Every time the applet needs to repaint its interface |
| `stop()` | Pauses active execution | Each time the applet page is hidden |
| `destroy()` | Performs resource cleanup operations | Once, prior to unloading |
