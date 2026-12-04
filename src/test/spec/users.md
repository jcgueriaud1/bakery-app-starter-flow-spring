# Users

<!-- DRAFT from discovery (spike #859). Sign-off: resolve every marker, then merge. -->

> [source only] Saving and deleting a user go through the Crud's Save and Delete buttons, which only work in a browser (.out-of-scope/crud-wrapper.md). No scenario here saves or deletes a user.
> [seen only] The Crud's four built-in buttons have no name on Browserless.

## A barista opening Users is refused {#users.barista-refused}
Actor: barista (barista@vaadin.com) · Opens: /users

- see link “Go to the front page.”   [observed: confirm]
- see no link “Users”   [observed: confirm]

## An admin sees the users {#users.admin-list}
Actor: admin (admin@vaadin.com) · Opens: /users

- see row where Email is “barista@vaadin.com” in grid   [observed: confirm]

## A new user's weak password is refused with a message {#users.password-rule}
Actor: admin (admin@vaadin.com) · Opens: /users

- click button (id “action”) in search bar
  <!-- ✗ Changed nothing -->
- fill password field “Password” with “abc”   [source only] the recorded line masks the typed value as “••••”; a spec has to state it to be generated
  <!-- ✔ 1/1 -->
  <!-- ~ password field “Password”: valid → invalid (“need 6 or more chars, mixing digits, low…”) -->
- see password field “Password” invalid   [observed: confirm]
- see password field “Password” with error message “need 6 or more chars, mixing digits, lowercase and uppercase letters”   [source only] the walk's own line is masked (“••••”), filed as #944; this is the message the source sets
