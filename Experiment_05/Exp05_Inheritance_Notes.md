# Experiment 05 — Inheritance | Notes

---

## What is Inheritance?

Think of inheritance like a **family inheritance**:
- A **parent** has characteristics like `eyeColor`, `height`, and `surname`.
- A **child** inherits all these characteristics from the parent without having to define them again.
- The child can also develop **unique characteristics** (e.g., `playGuitar()`, `programmingSkills`), which the parent does not have.
- In Java, the subclass (`StudentDetails`) inherits variables and methods from the superclass (`Student`) and can add its own methods (like `input()`).

---

## Types of Inheritance in Java

Java supports classes inheriting in three main structures:

1. **Single Inheritance:** Subclass inherits from one superclass.
   ```text
   Class A (Student) ──> Class B (StudentDetails)
   ```
2. **Multilevel Inheritance:** A chain of inheritance.
   ```text
   Class A (Person) ──> Class B (Student) ──> Class C (StudentDetails)
   ```
3. **Hierarchical Inheritance:** Multiple classes inherit from one superclass.
   ```text
   Class A (Student) ──┐
                       ├──> Class B (CS_Student)
                       └──> Class C (IT_Student)
   ```

---

## The Diamond Problem (Why Multiple Class Inheritance is Disabled)

```text
       ┌───────────┐
       │  Class A  │
       └─────┬─────┘
             │
      ┌──────┴──────┐
      ▼             ▼
┌───────────┐ ┌───────────┐
│  Class B  │ │  Class C  │  (Both override process() from A differently)
└─────┬─────┘ └─────┬─────┘
      │             │
      └──────┬──────┘
             ▼
       ┌───────────┐
       │  Class D  │  (Extends B and C. Which process() should D run?)
       └───────────┘
```

If class `D` inherits from both `B` and `C`, and tries to call a method inherited from both, the compiler cannot decide which version to use. To prevent this ambiguity, Java does **not** allow a class to inherit from multiple classes.

---

## Access Modifiers & Inheritance

| Modifier | Accessible in Subclass (Same Package) | Accessible in Subclass (Different Package) |
|----------|---------------------------------------|--------------------------------------------|
| `public` | Yes | Yes |
| `protected` | Yes | Yes (via inheritance only) |
| default | Yes | No |
| `private` | No | No |
