\# Product and Electronic Product Details



\## Problem

Every product has a product name and price. An electronic product additionally has a

warranty period. The electronic product class should calculate the final price after

applying a discount to the price inherited from the superclass. Create a superclass

`Product` with `productName` and `price`, and a subclass `ElectronicProduct` with

`warrantyPeriod`. Use `super` to access the inherited price, calculate the discounted

price, and display the details.



\## Discount Used

A fixed 10% discount on the product price.



\## Class Structure

| Class | Role | Members |

|-------|------|---------|

| `Product` | Superclass | productName, price, `displayDetails()` |

| `ElectronicProduct` | Subclass (`extends Product`) | warrantyPeriod, `calculateDiscountedPrice()`, overridden `displayDetails()` |



\## Concepts

Inheritance, `super.field`, `super.method()`, `super()` constructor call, method overriding



\## Run

```bash

javac Product.java ElectronicProduct.java Main.java

java Main

```



\## Output

```

PRODUCT AND ELECTRONIC PRODUCT DETAILS

Product Name: Laptop

Price: Rs. 60000.00

Warranty Period: 2 years

Discount: 10%

Discounted Price: Rs. 54000.00

\--------------------------

Product Name: Headphones

Price: Rs. 2500.00

Warranty Period: 1 years

Discount: 10%

Discounted Price: Rs. 2250.00

\--------------------------

```

