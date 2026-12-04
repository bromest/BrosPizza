# Bro's Pizza

A console-based Java point-of-sale and order management application for **Bro's Pizza**, built with clean package separation, object-oriented design principles, `BigDecimal` currency calculations, Java Streams, functional interfaces (`@FunctionalInterface`), NIO file persistence, and JUnit 5 unit testing.

## Features

* **Interactive Console Ordering (`com.pluralsight.ui.UserInterface`):**
  * Build custom pizzas with selectable size (`SMALL` 8", `MEDIUM` 12", `LARGE` 16"), crust type (`THIN`, `REGULAR`, `THICK`, `CAULIFLOWER`), optional stuffed crust, meats, cheeses, regular toppings, extra topping portions, sauces, and sides.
  * Add drinks (`SMALL`, `MEDIUM`, `LARGE`) with custom flavors and garlic knots (`$1.50` per order).
  * View live itemized order summaries and totals before checkout.
* **Checkout Validation (`Order.isValidForCheckout()`):**
  * Prevents checking out empty orders; requires at least one pizza, drink, or garlic knots item.
* **Automated Tiered Discounts (`com.pluralsight.order.Discount`):**
  * Orders **strictly greater than `$40.00` and strictly less than `$60.00`** (`$40.01` – `$59.99`) automatically receive **10% off**.
  * Orders of **`$60.00` or more** (`>= $60.00`) automatically receive **15% off**.
  * Orders of **`$40.00` or less** incur no discount.
* **Timestamped Receipt Generation (`com.pluralsight.receipt.ReceiptManager`):**
  * Displays itemized `SUBTOTAL`, `DISCOUNT` (when applied), and `TOTAL` on checkout.
  * Saves confirmed receipts as UTF-8 `.txt` files inside the `receipts/` directory (`yyyyMMdd-HHmmss.txt`).

## Menu & Pricing

### Pizzas (`PizzaSize` & `ToppingCategory`)

| Size | Base Price | Meat Topping | Extra Meat | Cheese Topping | Extra Cheese | Regular Toppings / Sauces / Sides |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **Personal (8")** | `$8.50` | `$1.00` | `$0.50` | `$0.75` | `$0.30` | Included |
| **Medium (12")** | `$12.00` | `$2.00` | `$1.00` | `$1.50` | `$0.60` | Included |
| **Large (16")** | `$16.50` | `$3.00` | `$1.50` | `$2.25` | `$0.90` | Included |

### Drinks & Sides

* **Drinks (`DrinkSize`):** Small `$2.00` | Medium `$2.50` | Large `$3.00`
* **Garlic Knots (`GarlicKnots`):** `$1.50` per order

## Project Structure

```
BrosPizza/
├── pom.xml
├── receipts/                                      # Saved customer receipts (yyyyMMdd-HHmmss.txt)
└── src/
    ├── main/java/com/pluralsight/
    │   ├── App.java                               # Application entry point
    │   ├── menu/                                  # Domain models, pricing contracts & menu enums
    │   │   ├── Pricable.java                      # Pricing contract returning BigDecimal
    │   │   ├── MenuItem.java                      # Abstract base class for orderable items
    │   │   ├── Pizza.java                         # Customizable pizza item
    │   │   ├── Drink.java                         # Sized & flavored drink item
    │   │   ├── GarlicKnots.java                   # Quantity-based garlic knots item
    │   │   ├── Topping.java                       # Topping name and category pair
    │   │   ├── PizzaSize.java                     # Pizza sizes and size-based pricing tiers
    │   │   ├── CrustType.java                     # THIN, REGULAR, THICK, CAULIFLOWER
    │   │   ├── ToppingCategory.java               # MEAT, CHEESE, REGULAR
    │   │   └── DrinkSize.java                     # SMALL, MEDIUM, LARGE drink pricing
    │   ├── order/                                 # Order state, validation & discount rules
    │   │   ├── Order.java                         # Order management, totals & receipt formatting
    │   │   └── Discount.java                      # @FunctionalInterface for order total discounts
    │   ├── receipt/                               # File persistence
    │   │   └── ReceiptManager.java                # NIO file persistence for receipts
    │   └── ui/                                    # Console user interface
    │       └── UserInterface.java                 # Console menus, user prompts & checkout flow
    └── test/java/com/pluralsight/
        ├── OrderTest.java                         # Checkout rules, discount boundaries & receipt tests
        └── ReceiptManagerTest.java                # Null-safety & receipt persistence tests
```

## Class Diagram

```mermaid
classDiagram
    direction TB

    namespace menu {
        class Pricable {
            <<interface>>
            +getPrice() BigDecimal
        }

        class MenuItem {
            <<abstract>>
            -String itemName
            +MenuItem(String itemName)
            +getItemName() String
            +getDescription()* String
        }

        class Pizza {
            -PizzaSize size
            -CrustType crustType
            -boolean stuffedCrust
            -List~Topping~ toppings
            -List~Topping~ extraToppings
            -List~String~ sauces
            -List~String~ sides
            +addTopping(Topping) void
            +addExtraTopping(Topping) void
            +addSauce(String) void
            +addSide(String) void
            +calculatePrice() BigDecimal
            +getPrice() BigDecimal
            +getDescription() String
        }

        class Drink {
            -DrinkSize size
            -String flavor
            +getSize() DrinkSize
            +getFlavor() String
            +getPrice() BigDecimal
            +getDescription() String
        }

        class GarlicKnots {
            -int quantity
            +getQuantity() int
            +getPrice() BigDecimal
            +getDescription() String
        }

        class Topping {
            -String name
            -ToppingCategory category
            +getName() String
            +getCategory() ToppingCategory
        }

        class PizzaSize {
            <<enumeration>>
            SMALL
            MEDIUM
            LARGE
        }

        class CrustType {
            <<enumeration>>
            THIN
            REGULAR
            THICK
            CAULIFLOWER
        }

        class ToppingCategory {
            <<enumeration>>
            MEAT
            CHEESE
            REGULAR
        }

        class DrinkSize {
            <<enumeration>>
            SMALL
            MEDIUM
            LARGE
        }
    }

    namespace order {
        class Discount {
            <<functional interface>>
            +apply(BigDecimal total) BigDecimal
        }

        class Order {
            -List~MenuItem~ items
            -Discount discount
            +addItem(MenuItem) void
            +removeItem(MenuItem) boolean
            +isValidForCheckout() boolean
            +calculateTotal() BigDecimal
            +calculateTotal(Discount) BigDecimal
            +setDiscount(Discount) void
            +getDiscount() Discount
            +calculateDiscountedTotal() BigDecimal
            +sortItems() void
            +getItems() List~MenuItem~
            +getReceipt() String
        }
    }

    namespace receipt {
        class ReceiptManager {
            +saveReceipt(Order)$ void
        }
    }

    namespace ui {
        class UserInterface {
            -Scanner scanner
            -Order order
            +start() void
            -runOrderScreen() void
            -createPizza() Pizza
            -createDrink() Drink
            -createGarlicKnots() GarlicKnots
            -checkout() boolean
        }
    }

    class App {
        +main(String[] args)$ void
    }

    Pricable <|.. MenuItem
    MenuItem <|-- Pizza
    MenuItem <|-- Drink
    MenuItem <|-- GarlicKnots

    Pizza --> PizzaSize
    Pizza --> CrustType
    Pizza "1" *-- "*" Topping : toppings / extraToppings
    Topping --> ToppingCategory
    Drink --> DrinkSize

    Order "1" o-- "*" MenuItem : items
    Order --> Discount : discount
    ReceiptManager ..> Order : saves receipt

    UserInterface --> Order : manages
    UserInterface ..> ReceiptManager : saves receipt
    App ..> UserInterface : launches
```

## Getting Started

### Prerequisites

* **Java Development Kit (JDK) 17** or higher
* **Apache Maven 3.8+** (or the included Maven Wrapper `./mvnw`)

### Build & Run

1. **Compile the project:**
   ```bash
   mvn clean compile
   ```

2. **Run the console application:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.pluralsight.App"
   ```
   *(Or run `App.main` directly from IntelliJ IDEA.)*

### Run Unit Tests

Execute the JUnit 5 test suite (`OrderTest` and `ReceiptManagerTest`):

```bash
mvn test
```

#### Covered Test Scenarios

* **`OrderTest`:**
  * Rejects empty orders during checkout (`emptyOrderIsNotValidForCheckout`)
  * Permits drink-only and garlic-knots-only orders (`drinkOnlyOrderIsValidForCheckout`, `garlicKnotsOnlyOrderIsValidForCheckout`)
  * Throws `IllegalArgumentException` when adding `null` items (`addingNullItemThrowsException`)
  * Verifies tiered discount thresholds at `$40.00`, `$40.10`, `$59.99`, `$60.00`, and `$60.10` (`discountBoundariesApplyExpectedRates`)
  * Verifies receipt formatting with and without an active discount (`receiptIncludesSubtotalDiscountAndTotalWhenDiscountApplied`, `receiptOmitsDiscountLineWhenNoDiscountApplied`)
* **`ReceiptManagerTest`:**
  * Throws `NullPointerException` when saving a `null` order (`saveReceiptWithNullOrderThrowsNullPointerException`)
