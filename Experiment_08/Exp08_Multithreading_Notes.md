# Experiment 08 — Multithreading | Notes

---

## What is Multithreading?

Think of multithreading like a **busy restaurant kitchen**:
- **Single-threaded kitchen** = one chef who cooks, chops vegetables, washes dishes, and serves meals one after another. If the chef is waiting for water to boil, the entire kitchen stops.
- **Multi-threaded kitchen** = multiple chefs (threads) working at the same time. One chef is boiling water, another is chopping onions, and a third is plating the food. If one chef is waiting for water to boil, other chefs continue working.

---

## Life Cycle of a Thread

A thread goes through several distinct states during its life cycle:

```text
  ┌────────┐  start()   ┌──────────┐  scheduler  ┌─────────┐
  │  New   ├───────────>│ Runnable ├────────────>│ Running │
  └────────┘            └────▲─────┘             └────┬────┘
                             │                        │
                    yield() /│                        │ sleep() / wait()
                    resume() │                        │
                             │                        ▼
                        ┌────┴─────┐             ┌─────────┐
                        │ Runnable │<────────────│ Blocked │
                        └──────────┘  wake up    └─────────┘
                             │
                             │ run() finishes
                             ▼
                        ┌──────────┐
                        │Dead/Term.│
                        └──────────┘
```

1. **New:** The thread instance is created but `start()` has not been called.
2. **Runnable:** `start()` has been called, and the thread is ready to run, waiting for CPU allocation.
3. **Running:** The thread is currently executing its task (the code inside `run()`).
4. **Blocked / Waiting:** The thread is temporarily suspended (due to `sleep()`, `wait()`, or waiting for I/O).
5. **Terminated / Dead:** The thread has completed executing its `run()` method.

---

## Thread Class vs. Runnable Interface

| Aspect | Extending Thread Class | Implementing Runnable Interface |
|--------|------------------------|---------------------------------|
| **Inheritance** | Class cannot extend any other class (due to single inheritance restriction). | Class can still extend another parent class while implementing Runnable. |
| **Object Sharing** | Each thread creates a unique object instance. | Multiple threads can share the same `Runnable` target instance. |
| **Use case** | Simple thread tasks with no need for a complex inheritance hierarchy. | Best practice for object-oriented designs, modular architectures. |
