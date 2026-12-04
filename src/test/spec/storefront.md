# Storefront

<!-- DRAFT from discovery (spike #859). Sign-off: resolve every marker, then merge. -->

> [seen only] The View Diff can't see inside Templates: every step here reads “Changed nothing” and the checks “Misplaced assertion”. Both are false (#943).
> [seen only] Searching the storefront filters on a client-side event that Browserless can't fire: typing “Ada” left 172 orders. No scenario here; it would need a browser.
> [seen only] The order dialog has no header title; the Findable View leaves it out with an error (#942).

## A new order can be sent to review once the customer is filled in {#order.review-enabled}
Actor: barista (barista@vaadin.com) · Opens: /storefront

- click button (id “action”) in search bar in storefront view
  <!-- ✗ Changed nothing -->
- fill text field (id “customerName”) with “Ada Lovelace” in order editor in storefront view
  <!-- ✗ Changed nothing -->
- fill text field (id “customerNumber”) with “555-0100” in order editor in storefront view
  <!-- ✗ Changed nothing -->
- see button (id “review”) enabled in order editor in storefront view   [observed: confirm]
  <!-- ⚠ Misplaced assertion: fill text field (id “customerNumber”) with “555-0100” in order editor in storefront view didn't change it -->

## Cancelling a started order asks to discard it {#order.discard-confirm}
Actor: barista (barista@vaadin.com) · Opens: /storefront

- click button (id “action”) in search bar in storefront view
  <!-- ✗ Changed nothing -->
- fill text field (id “customerName”) with “Ada Lovelace” in order editor in storefront view
  <!-- ✗ Changed nothing -->
- click button (id “cancel”) in order editor in storefront view
  <!-- ✗ Changed nothing -->
- see confirm dialog open in storefront view   [observed: confirm]
  <!-- ⚠ Misplaced assertion: click button (id “cancel”) in order editor in storefront view didn't change it -->
