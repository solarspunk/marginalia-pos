# Marginalia Café - Point of Sale System
A command line point of sale application for Marginalia Café, an artisanal and book-lined coffee shop, tea house, and pâtisserie. Built in Java, this app replaces a pen-and-paper system with an interactice CLI that takes care of ordering, customization, pricing, tipping, and receipt generation for record-keeping. 

---
## Screenshots

![Start Screen](screenshots/start-screen.png)
![Order Screen](screenshots/order-screen.png)
![Edit Order](screenshots/edit-order.png)
![Receipt](screenshots/receipt.png)

---
## Features
* Order specialty coffee, tea, and pastries
* Full drink customization (syrups, milk alternatives, extra espresso, and other premium addons)
* A seasonal and base menu, stored in separate editable CSV files
* Pastry of the day offered at checkout
* Edit order before finalizing purchase
* A selection of tip sizes
* Customer signature collection
* Automatic receipt generation; individually named by unique date and time

---
## OOP Concepts
'Coffee', 'Tea', and 'Pastry' extend 'MenuItem' class. 'OneSizeCoffee' extends 'CoffeeOption' and overrides 'isOneSize()' method to skip size selection for one-size espresso drinks.
(Inheritance)

'MenuItem' is an abstract class that includes 'calculatePrice()' and 'toString()' as abstract methods, so subclasses have to define it's own implementation. (Abstraction)

'Order' has 'List<MenuItem>', and 'Coffee', 'Tea', and 'Pastry' extend 'MenuItem' (Polymorphism)

---
## Project Structure
```
marginalia-pos/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/marginalia/
│       │       ├── Main.java
│       │       ├── model/
│       │       │   ├── MenuItem.java
│       │       │   ├── Coffee.java
│       │       │   ├── CoffeeOption.java
│       │       │   ├── OneSizeCoffee.java
│       │       │   ├── Tea.java
│       │       │   ├── Pastry.java
│       │       │   ├── Addon.java
│       │       │   ├── Order.java
│       │       │   ├── enums/
│       │       │   │   ├── AddonType.java
│       │       │   │   ├── CoffeeType.java
│       │       │   │   ├── Size.java
│       │       │   │   ├── TeaType.java
│       │       │   │   └── Temperature.java
│       │       │   └── interfaces/
│       │       │       ├── Chargeable.java
│       │       │       └── Customizable.java
│       │       ├── service/
│       │       │   ├── MenuService.java
│       │       │   ├── OrderService.java
│       │       │   ├── PricingService.java
│       │       │   └── ReceiptService.java
│       │       └── ui/
│       │           ├── StartScreen.java
│       │           ├── OrderScreen.java
│       │           ├── AddCoffeeScreen.java
│       │           ├── AddTeaScreen.java
│       │           ├── AddPastryScreen.java
│       │           └── CheckoutScreen.java
│       └── resources/
│           └── data/
│               ├── menus/
│               │   ├── base-menu.csv
│               │   └── seasonal-menu.csv
│               └── receipts/
├── screenshots/
│
├── .gitignore
├── pom.xml
└── README.md
```

---

## How to Run

**Prerequisites:** Java 17, Maven

```bash
# Clone the repository
git clone https://github.com/solarspunk/marginalia-pos.git
cd marginalia-pos
 
# Build the project
mvn compile
 
# Run the application
mvn exec:java -Dexec.mainClass="com.marginalia.Main"
```
 
---
## Menu System
The menu system is droven by two CSV files located in 'src/main/resources/data/menus'

base-menu.csv - permanent menu, which contains all standard offerings
seasonal-menu.csv - limited time menu; can be edited throughout the seasons

To update the menu, edit CSV files directly. Types are:
COFFEE
COFFEE_ONE_SIZE
ADDON
TEA
PASTRY

---
## Receipt Generation
When order is confirmed, a .txt file is saved in 'src/main/resources/data/receipts/' and is named by time and date. 