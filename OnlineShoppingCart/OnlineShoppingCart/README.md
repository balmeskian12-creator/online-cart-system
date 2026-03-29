# Online Shopping Cart System
### OOP Final Project — Java Programming | Academic Year 2025–2026

---

## Project Description
A fully functional console-based (CLI) Online Shopping Cart application built in Java,
demonstrating all four OOP pillars: Encapsulation, Inheritance, Polymorphism, and Abstraction.

---

## Group Members & Roles
| Role                | Member         | Responsibilities                                      |
|---------------------|----------------|-------------------------------------------------------|
| Project Lead        | [Member 1]     | GitHub management, task coordination, deadlines       |
| Lead Developer      | [Member 2]     | Core class hierarchy, OOP design, code review         |
| UI / Logic Developer| [Member 3]     | Console UI (ShoppingApp), input/output, testing       |
| Documentation Lead  | [Member 4]     | UML diagram, project report, README, presentation     |

---

## How to Compile and Run

### Requirements
- Java 11 or higher
- Terminal / Command Prompt

### Compile
```bash
javac -d out src/com/shoppingcart/model/*.java src/com/shoppingcart/service/*.java src/com/shoppingcart/ui/*.java
```

### Run
```bash
java -cp out com.shoppingcart.ui.ShoppingApp
```

---

## Project Structure
```
OnlineShoppingCart/
├── src/
│   └── com/shoppingcart/
│       ├── model/
│       │   ├── Product.java          (Abstract class — Abstraction)
│       │   ├── Electronics.java      (Subclass — Inheritance, Polymorphism)
│       │   ├── Clothing.java         (Subclass — Inheritance, Polymorphism)
│       │   ├── Food.java             (Subclass — Inheritance, Polymorphism)
│       │   ├── CartItem.java         (Composition with Product)
│       │   ├── User.java             (Encapsulation)
│       │   ├── Order.java            (Composition with CartItem + User)
│       │   └── Discountable.java     (Interface — Abstraction)
│       ├── service/
│       │   ├── ShoppingCart.java     (Implements Discountable, uses HashMap)
│       │   ├── Catalog.java          (HashMap-backed product store)
│       │   └── OrderService.java     (Order placement & history)
│       └── ui/
│           └── ShoppingApp.java      (CLI Main application)
├── docs/                             (Javadoc output)
├── uml/                              (UML Class Diagram)
└── README.md
```

---

## OOP Concepts Demonstrated

| Pillar          | Where Applied                                                              |
|-----------------|----------------------------------------------------------------------------|
| Encapsulation   | All fields private in Product, User, Order; validated setters throughout   |
| Inheritance     | Electronics, Clothing, Food all extend abstract Product                    |
| Polymorphism    | getDetails(), getCategory() overridden in each subclass; Discountable iface|
| Abstraction     | Abstract Product class, Discountable interface                              |

---

## Java Collections Used
- `HashMap<String, Product>` in Catalog — O(1) product lookup by ID
- `HashMap<String, CartItem>` in ShoppingCart — fast cart item management
- `HashMap<String, Order>` in OrderService — order history storage
- `ArrayList<CartItem>` in Order — ordered list of purchased items

---

## Exception Handling
- Try-catch used in: checkout(), addToCart(), applyDiscount(), getIntInput()
- Custom messages for: invalid discount codes, insufficient stock, empty cart, invalid input

---

## Dependencies
- Java Standard Library only (no external libraries required)

---

## Generate Javadoc
```bash
javadoc -d docs src/com/shoppingcart/**/*.java
```
