# Cookie Shop

## Product
Our product is cookies. The user orders one cookie and can customise it.

## Features
- The user picks one of 3 cookies: Chocolate Chip, Oatmeal or Butter.
- The user can add toppings: Sprinkles, Nuts or Extra Chocolate. More than one topping can be added.
- The user can add a glaze: Caramel or Honey. Only one glaze is allowed, so these two are mutually exclusive.
- The user can remove the last extra they added (undo).
- After every step the user gets a notification with the new cookie and price. The kitchen also gets its own messages.
- Before paying, the app prints a receipt with the cookie, each extra and the total.
- The user can confirm or cancel the order.
- Payment is imitated: cash (the app shows the change) or card (last 4 digits).
- If the user types something wrong, the app does not crash, it just asks again.

## Design patterns

### Creational: Factory
We used the Factory pattern in `CookieFactory`. When the user types 1, 2 or 3, the factory creates the right cookie.
We chose it because then `Main` does not need to know about every cookie class. If we want a new cookie, we only add a new class and one line in the factory.

### Structural: Decorator
We used the Decorator pattern for toppings and glazes. `CookieDecorator` holds a cookie inside it, and every topping (for example `Nuts`) adds its name and price to that cookie.
We chose it because the user can add any number of toppings in any order, and we don't need a separate class for every combination. It also made undo easy: we just take off the last layer. The abstract `Glaze` class helps us check if the cookie already has a glaze.

### Behavioural: Observer
We used the Observer pattern for notifications. `Order` keeps a list of observers and tells all of them when something changes. We have two observers: `CustomerNotifier` and `KitchenNotifier`, and each one shows its own message.
We chose it because `Order` does not need to know who is listening. We can add another observer later without changing `Order`.

## OOP principles
- Encapsulation: fields are private and we use them through methods.
- Inheritance: the cookies extend `BaseCookie`, toppings extend `CookieDecorator`, glazes extend `Glaze`.
- Abstraction: we have the interfaces `Cookie`, `OrderObserver` and `Payable`, and the abstract classes `BaseCookie`, `CookieDecorator` and `Glaze`.
- Polymorphism: the same `Cookie` variable can be a plain cookie or a cookie with toppings, and the same `Payable` variable can be cash or card.

## Git usernames
- shahzodabaxramjanova – 00017880
- zuju-coder – 00021416

## Notes
- Run `Main.java` to start the app.
- Choose options by typing the number from the menu.
- One run = one order with one cookie.
- Prices are in dollars.
- To change the glaze, remove the current one first, then add the new one.
