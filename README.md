# FoodieHub

A Java Swing desktop prototype for an online food ordering workflow. FoodieHub demonstrates object-oriented programming, interactive menu browsing, cart management, customer discounts, coupon validation, billing, receipts, and local order history.

> This is an academic prototype. It does not connect to restaurants, payment gateways, or a live delivery service.

## Features

- Browse a food menu with photographs, search, and category filters
- Add items to a cart and change quantities
- Enter customer and delivery details
- Apply regular or premium customer discounts and eligible coupons
- Calculate subtotal, delivery charge, and final total in Indian rupees
- Choose simulated UPI, card, or cash-on-delivery payment
- View and export a receipt
- Save and view order history locally
- Switch between light and dark themes
- View simulated order tracking

## Tech stack

- Java (JDK 8 or newer)
- Java Swing and AWT
- UTF-8 text file storage; no database

## Requirements

- JDK 8 or newer
- A desktop environment that can run Java Swing

## Run the application

From the project root, compile the source files and launch the app:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Keep the `images/` folder beside `src/` so the menu photographs can be loaded using the application's relative paths.

## Run the tests

```bash
javac -encoding UTF-8 -cp out -d out tests/BillingTest.java
java -cp out BillingTest
```

The test program checks billing and local order persistence.

## Project structure

```text
FoodieHub/
├── src/        Java application source
├── images/     Menu photographs
├── tests/      BillingTest.java
├── data/       Local order history (created/used by the app)
└── out/        Compiled classes (created by javac)
```

Key classes include `FoodOrderingGUI` for the interface, `Customer` with `RegularCustomer` and `PremiumCustomer` for customer-specific discounts, `ShoppingCart` for cart calculations, `Billing` for totals and coupons, and `OrderStore` for local order records.

## Data and limitations

Order history is stored locally in a UTF-8 text file. Payment methods and delivery tracking are simulated. The application is intended for learning and demonstration; it does not process real payments or place live orders.

## Team

**Group No. 11**

- Samriddhi Singh — 25SCSE1010667
- Divyansh Rajpoot — 25SCSE1011129
- Md Saif — 25SCSE1010163
