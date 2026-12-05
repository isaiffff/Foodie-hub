# FoodieHub 3.0
Java Swing academic desktop ordering simulation. Requires JDK 8 or newer.
Open this folder in VS Code, then run from the project root:

    javac -encoding UTF-8 -d out src/*.java
    java -cp out Main

Optional food photos: copy your existing images folder into this project. Names: pizza.jpg, farmhouse.jpg, paneer.jpg, burger.jpg, cheeseburger.jpg, paneerburger.jpg, pasta.jpg, redpasta.jpg, fries.jpg, garlicbread.jpg, coffee.jpg, shake.jpg. Missing photos show category placeholders.

Profile is session-only. History persists locally in data/orders.txt, including customer details in reversible Base64 (not encryption). Use fictional details for demonstrations. Delete the data folder to reset history. Payments and tracking are simulated. Tracking advances automatically after 2, 10, 20 and 35 minutes. Receipts export as UTF-8 text. No server, database, live delivery or payment integration.

Tests:
    javac -encoding UTF-8 -cp out -d out tests/BillingTest.java
    java -cp out BillingTest
