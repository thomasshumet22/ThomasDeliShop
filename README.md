# Thomas & Co. Bodega 🥪✨

Thomas & Co. Bodega is a Java console application where a user can build a custom sandwich order, add drinks and chips, and generate a receipt saved to a file. It’s designed like a simple deli ordering system that could sit on a cashier’s computer.

The focus of this project is using object-oriented programming (OOP) with multiple classes (Sandwich, Order, Drink, Chips, UserInterface, ReceiptWriter) and handling pricing logic and file output in a clean way.

---

## Features

- **Home Menu**
  - `1) New Order`
  - `0) Exit`

- **Order Menu**
  - `1) Add Sandwich`
  - `2) Add Drink`
  - `3) Add Chips`
  - `4) Checkout`
  - `0) Cancel Order`

- **Custom Sandwich Builder**
  - Choose bread type (white, wheat, rye, wrap)
  - Choose size (4", 8", 12")
  - Choose toasted or not
  - Add meats (with optional “extra” meat)
  - Add cheeses (with optional “extra” cheese)
  - Add regular toppings (included in base price)
  - Add sauces (included in base price)
  - Live price is built up inside the `Sandwich` class

- **Drinks & Chips**
  - Drinks: Small, Medium, Large with different prices
  - Chips: flat price per bag

- **Checkout & Receipts**
  - Shows a full order summary (all sandwiches, drinks, chips)
  - Shows the final total
  - Saves a text receipt to a `receipts` folder using a timestamp filename (e.g. `20251112-103208.txt`)

---

## Tech / Concepts Used

- Java (console / CLI app)
- Object-Oriented Programming:
  - Classes: `Sandwich`, `Order`, `Drink`, `Chips`, `UserInterface`, `ReceiptWriter`
  - Encapsulation of pricing logic inside model classes
- File I/O:
  - `FileWriter` / `BufferedWriter` for receipts
- Basic input validation:
  - Sandwich size restricted to 4, 8, or 12
  - Simple yes/no prompts
- Package structure:
  - `com.pluralsight` – main application
  - `com.pluralsight.ui` – user interface / menus
  - `com.pluralsight.models` – data models (order items)
  - `com.pluralsight.util` – utilities (receipt writer)

---

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/YOUR-REPO-NAME.git
   cd YOUR-REPO-NAME
Open the project in IntelliJ IDEA.

Make sure the SDK is set and the project builds.

Run the Application (or Main) class that contains the public static void main(String[] args) method.

Use the menus in the console to:

Start a new order

Add sandwiches / drinks / chips

Checkout and generate a receipt

Example Flow
Sample run (short version):

text
Copy code
===== DELI-cious Custom Shop =====
1) New Order
0) Exit
Enter your choice: 1

===== 🧺 Order Menu =====
1) Add Sandwich
2) Add Drink
3) Add Chips
4) Checkout
0) Cancel Order
Enter your choice: 1

--- Build Your Sandwich ---
Choose bread type (white, wheat, rye, wrap): wheat
Choose size (4, 8, 12 inches): 8
Toasted? (yes/no): yes

Add meats (steak, ham, salami, roast beef, chicken, bacon). Type 'done' to stop.
Meat: chicken
Extra meat? (yes/no): yes
Meat: done

Add cheeses (american, provolone, cheddar, swiss). Type 'done' to stop.
Cheese: provolone
Extra cheese? (yes/no): no
Cheese: done

Add regular toppings (lettuce, peppers, onions, tomatoes, jalapeños, cucumbers, pickles, guacamole, mushrooms). Type 'done' to stop.
Topping: lettuce
Topping: onions
Topping: done

Add sauces (mayo, mustard, ketchup, ranch, thousand island, vinaigrette). Type 'done' to stop.
Sauce: ranch
Sauce: done
✅ Sandwich added to order!

===== 🧺 Order Menu =====
1) Add Sandwich
2) Add Drink
3) Add Chips
4) Checkout
0) Cancel Order
Enter your choice: 2

--- Add a Drink ---
Enter size (Small, Medium, Large): Medium
Enter flavor (e.g., Coke, Sprite): Coke
✅ Drink added!

===== 🧺 Order Menu =====
1) Add Sandwich
2) Add Drink
3) Add Chips
4) Checkout
0) Cancel Order
Enter your choice: 4

--- Checkout ---
===== ORDER SUMMARY =====
Sandwich 1:
8" Wheat (toasted) - $11.10
   Meats: Chicken (extra)
   Cheeses: Provolone
   Toppings: Lettuce, Onions
   Sauces: Ranch
Drink 1: Medium drink (Coke) - $2.50
-------------------------
TOTAL: $13.60

Confirm order? (yes/no): yes
✅ Receipt saved to: src/resources/receipts/20251112-103208.txt
Pricing Summary
Base Sandwich Prices

4" – $5.50

8" – $7.00

12" – $8.50

Meats (per meat)

4" – $1.00

8" – $2.00

12" – $3.00

Extra meat: $0.50 / $1.00 / $1.50 (based on size)

Cheeses (per cheese)

4" – $0.75

8" – $1.50

12" – $2.25

Extra cheese: $0.30 / $0.60 / $0.90

Regular toppings & sauces

Included in the base price

Drinks

Small – $2.00

Medium – $2.50

Large – $3.00

Chips

Flat – $1.50

Pricing logic lives inside the Sandwich, Drink, and Chips classes so the UI doesn’t need to know any of these numbers directly.

Interesting Code: Sandwich Pricing Logic
One piece of code I found interesting to write was the sandwich pricing system.
Instead of calculating everything in the UI, I let the Sandwich object manage its own price as the user builds it.

The constructor sets a base price using basePriceForSize(sizeInInches).

addMeat() and addCheese() use helper methods like meatPriceForSize() and extraCheesePriceForSize() to add the right amount for each size.

Regular toppings and sauces are recorded but don’t change the price, since they’re included.

getSummary() returns a multi-line description with meats/cheeses marked as “(extra)” when needed.

This design made it easier to test pricing and kept the UI code focused on input and menus instead of money math.



📸 Screenshots
🏠 Home Screen


<img width="502" height="148" alt="main menu" src="https://github.com/user-attachments/assets/cdf02893-f0f7-4fe0-8a03-d323c7e611a6" />



🧺 Order Summary (before checkout)


<img width="731" height="408" alt="order screen" src="https://github.com/user-attachments/assets/698900b0-d937-4317-bdf7-11848efd8438" />


🧾 Receipt File (saved in receipts folder)



<img width="675" height="435" alt="receipt" src="https://github.com/user-attachments/assets/66029836-2a3f-405f-a9cf-5b9f9b12c545" />
