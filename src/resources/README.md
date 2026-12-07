# Cookie Shop

A console app for ordering a cookie.

## Product type
Cookies. The customer orders one cookie and can add toppings and a glaze to it.

## Main features
- Choose a cookie: Chocolate Chip, Oatmeal or Butter.
- Add toppings: Sprinkles, Nuts and Extra Chocolate. You can add as many as you like.
- Add a glaze: Caramel or Honey. Glazes are mutually exclusive, so a cookie can have only one. Picking a new glaze replaces the old one and keeps the other toppings.
- Remove the last extra you added.
- After each step the customer gets a message with the cookie and its price, and the kitchen gets its own short message.
- See a receipt with the cookie, each extra and its price, and the total.
- Confirm or cancel the order.
- Pay by cash or by card. For cash the app works out the change and accepts both 5.50 and 5,50. For card you enter the last 4 digits.
- Wrong input does not crash the app. It just asks again.

## Design patterns

### Simple Factory (creational)
`CookieFactory.createCookie(int choice)` makes the cookie the user picked from the menu.

We used it so `Main` doesn't have to know how each cookie is made. To add a new cookie, we write one class, add it to the factory and add it to the menu.

### Decorator (structural)
`CookieDecorator` is a `Cookie` that holds another `Cookie` inside it. Each topping and glaze (`Sprinkles`, `Nuts`, `ExtraChocolate`, `CaramelGlaze`, `HoneyGlaze`) gives its own name and price, and the decorator adds them to the cookie it wraps.

We used it because extras can be added in any order without a separate class for every mix. Each layer keeps the cookie under it, so undo just takes off the top layer, and the receipt can show every extra on its own line. When a second glaze is chosen, `Order` takes the old glaze out and uses `wrap()` to put the other toppings back.

### Observer (behavioural)
`Order` keeps a list of `OrderObserver` objects. Whenever the order changes, it calls `update(message, cookie)` on each of them. `CustomerNotifier` prints the message for the customer, and `KitchenNotifier` prints what the kitchen is doing.

We used it so `Order` doesn't need to know who is listening or how they show the message. We can add another listener later without changing `Order`.

## OOP principles
- Encapsulation: all object data is private and is reached through methods. Only the fixed `PRICE` constants can be read from other classes, and each price is written once.
- Inheritance: the cookies extend `BaseCookie`, the toppings extend `CookieDecorator`, and the glazes extend `Glaze`.
- Abstraction: `Cookie`, `OrderObserver` and `Payable` are interfaces, and `BaseCookie`, `CookieDecorator` and `Glaze` are abstract classes.
- Polymorphism: a `Cookie` variable can hold a plain or a decorated cookie, a `Payable` variable can hold `CashPayment` or `CardPayment`, and both notifiers are called through `OrderObserver`.

## Git log usernames
Each commit in the Git log screenshots shows who made it:

| Git username | Student ID |
|---|---|
| shahzodabaxramjanova | 00017880 |
| zuju-coder | 00021416 |

## Notes
- Run `Main.java` and type the number of the option you want.
- The app takes one order (one cookie) per run.
- Prices are in US dollars.
- If the name is left blank, the customer is called "Guest".
- Payment is only simulated. No real card data is needed or saved.
- The project was made with JDK 26.
- The class diagram and Git log screenshots are in `src/resources`.
