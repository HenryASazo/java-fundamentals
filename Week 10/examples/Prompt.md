# 🧾 Payment System Interface Design

In this task, you will design a simple payment system using interfaces in Java.

You will create an interface called `PaymentMethod` that defines methods for **authorizing** and **processing** payments. Then, you will implement two classes, `CreditCard` and `PayPal`, that represent different types of payment methods. Both classes should implement the `PaymentMethod` interface.

---

## ✅ Requirements

### 🔹 PaymentMethod Interface

Create an interface `PaymentMethod` with the following methods:

- `authorizePayment(double amount)`  
  _Simulates the authorization of a payment (e.g., return a message like "Payment authorized")._

- `processPayment(double amount)`  
  _Simulates the actual processing of the payment (e.g., return a message like "Payment processed")._

---

### 🔹 CreditCard Class

Implement the `PaymentMethod` interface in a `CreditCard` class.

- In the `authorizePayment` method, print:  
  `"Credit card payment authorized for $amount"`

- In the `processPayment` method, print:  
  `"Credit card payment of $amount processed"`

---

### 🔹 PayPal Class

Implement the `PaymentMethod` interface in a `PayPal` class.

- In the `authorizePayment` method, print:  
  `"PayPal payment authorized for $amount"`

- In the `processPayment` method, print:  
  `"PayPal payment of $amount processed"`

---

### 🔹 Main Class

In the `main` method:

- Create instances of `CreditCard` and `PayPal`.
- Call the `authorizePayment` and `processPayment` methods on both instances.

---

## 🖨️ Output Example:

Processing Credit Card Payment:
Credit card payment authorized for $100.5
Credit card payment of $100.5 processed.

Processing PayPal Payment:
PayPal payment authorized for $75.25
PayPal payment of $75.25 processed.
