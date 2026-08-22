# Rahul and his Sandwich Shop — Spring Dependency Injection Practice

## Question

> Create a class called `SandwichMaker`, that is dependent on two other classes
> called `Bread` and `Sauce`. This class has a function called `makeSandwich()`.
>
> Create two interfaces of type `Bread` and `Sauce` with a function called
> `getBreadType` and `getSauceType` respectively.
>
> Create two implementations of these two interfaces (so total 4 classes) —
> for `Bread`: Wheat and Multigrain; for `Sauce`: Mayo and Mustard.
>
> Use Dependency Injection to inject the `Bread` and `Sauce` dependencies into
> `SandwichMaker` and also to call the `makeSandwich` function of the
> `SandwichMaker` class.

## What the question is really asking

- `SandwichMaker` needs two things to do its job — a `Bread` and a `Sauce`.
  That "needs" relationship is the **dependency**.
- `Bread` and `Sauce` are interfaces — just contracts. Any class implementing
  them must provide `getBreadType()` / `getSauceType()`.
- Each interface needs 2 flavors implemented, so 4 concrete classes total.
- The key part: `SandwichMaker` should **never** do `new WheatBread()` itself.
  Spring creates the objects and hands them in — that's **Dependency
  Injection**. The injected objects are then used inside `makeSandwich()`.

## Concept (in short)

This project is a practical demo of `@Component`, `@Qualifier`, and
**constructor injection** in Spring. When multiple beans exist for the same
interface type (e.g. two `Bread` implementations), Spring can't autowire by
type alone — `@Qualifier` tells it exactly which bean to use, by name.

## File-wise Build Order (STEP 1 → STEP 4)

### STEP 1 — Interfaces (contracts)
| File | Purpose |
|---|---|
| `Bread.java` | Declares `getBreadType()` |
| `Sauce.java` | Declares `getSauceType()` |

### STEP 2 — Implementations (4 classes, 2 interfaces)
| File | Implements | Bean Name (`@Component("...")`) |
|---|---|---|
| `WheatBread.java` | `Bread` | `wheatbread` |
| `MultiGrainBread.java` | `Bread` | `multigrainbread` |
| `Mayo.java` | `Sauce` | `mayosauce` |
| `Mustard.java` | `Sauce` | `mustardsauce` |

The string passed to `@Component("...")` becomes the bean's name in the
Spring container. This name is what `@Qualifier` refers to in STEP 3, so it
has to match exactly.

### STEP 3 — `SandwichMaker.java` (where the dependencies are used)
- Uses **constructor injection** — `Bread` and `Sauce` come in through the
  constructor, not as directly-instantiated fields.
- Each constructor parameter has `@Qualifier("beanName")` to tell Spring
  exactly which implementation to inject.
- Only one constructor exists, so `@Autowired` isn't required — Spring
  auto-detects it (Spring 4.3+ behavior).

### STEP 4 — `SandwitchShopApplication.java` (entry point)
- `SpringApplication.run(...)` starts the Spring container — scans for
  `@Component` classes, creates the beans, and wires dependencies using
  `@Qualifier`.
- `context.getBean(SandwichMaker.class)` retrieves the fully-wired bean
  (Bread and Sauce already injected).
- `sandwitchmaker.makeSandwich()` is called and its return value is printed.
- `context.close()` shuts the container down cleanly.

## Expected Output

```
Making Sandwich with Wheat Bread and Mayo Sauce
```

(Because the constructor uses `@Qualifier("wheatbread")` and
`@Qualifier("mayosauce")`.)

## Try This

Change the `@Qualifier` values in `SandwichMaker`'s constructor to
`"multigrainbread"` and `"mustardsauce"`, then re-run — the output changes
automatically without touching any other code. That's the core benefit of
Dependency Injection: swapping a dependency doesn't require touching the
class that uses it.

## Bonus (optional extension)

Add a third dependency — a `Cheese` interface with `getCheeseType()`, plus
two implementations (`CheddarCheese`, `SwissCheese`) — and inject it as a
third constructor parameter in `SandwichMaker`. This checks whether the
2-dependency wiring pattern was actually understood, not just memorized.

## Quick Recap Table

| Step | What was built | Why |
|---|---|---|
| 1 | Interfaces (`Bread`, `Sauce`) | Define the contract |
| 2 | 4 Implementations | Two flavors per interface (Wheat/Multigrain, Mayo/Mustard) |
| 3 | `SandwichMaker` | Inject dependencies via constructor + `@Qualifier` |
| 4 | `SandwitchShopApplication` | Start the Spring container and run everything |