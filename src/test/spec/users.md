# Users

> Finding: Saving and deleting a user go through the Crud's Save and Delete buttons, which only work in a browser (.out-of-scope/crud-wrapper.md). No scenario here saves or deletes a user.
> Finding: The Crud's four built-in buttons have no name on Browserless.

## A barista opening Users is refused {#users.barista-refused}
Actor: barista (barista@vaadin.com) · Opens: /users

- see link “Go to the front page.”
- see no link “Users”

## An admin sees the users {#users.admin-list}
Actor: admin (admin@vaadin.com) · Opens: /users

- see row where Email is “barista@vaadin.com” in grid

## A new user's weak password is refused with a message {#users.password-rule}
Actor: admin (admin@vaadin.com) · Opens: /users

- click button (id “action”) in search bar
- fill password field “Password” with “abc”
- see password field “Password” invalid
- see password field “Password” with error message “need 6 or more chars, mixing digits, lowercase and uppercase letters”
