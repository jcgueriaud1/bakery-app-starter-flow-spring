# Storefront

> Finding: The View Diff can't see inside Templates: every step here reads “Changed nothing” and the checks “Misplaced assertion”. Both are false (#943).
> Finding: Searching the storefront filters on a client-side event that Browserless can't fire: typing “Ada” left 172 orders. No scenario here; it would need a browser.
> Finding: The order dialog has no header title; the Findable View leaves it out with an error (#942). The missing title itself is an accessibility finding for Bakery.

## A new order can be sent to review once the customer is filled in {#order.review-enabled}
Actor: barista (barista@vaadin.com) · Opens: /storefront

- click button (id “action”) in search bar in storefront view
- fill text field (id “customerName”) with “Ada Lovelace” in order editor in storefront view
- fill text field (id “customerNumber”) with “555-0100” in order editor in storefront view
- see button (id “review”) enabled in order editor in storefront view

## Cancelling a started order asks to discard it {#order.discard-confirm}
Actor: barista (barista@vaadin.com) · Opens: /storefront

- click button (id “action”) in search bar in storefront view
- fill text field (id “customerName”) with “Ada Lovelace” in order editor in storefront view
- click button (id “cancel”) in order editor in storefront view
- see confirm dialog open in storefront view
