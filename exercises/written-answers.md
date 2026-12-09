# Written exercise answers

## Chapter 3 · Relationships between classes

### 1. Account declarations from UML

```java
abstract class Account {
  protected double balance;

  public Account(double balance) {
    this.balance = balance;
  }

  public void deposit(double amount) {
    throw new UnsupportedOperationException();
  }

  public abstract boolean withdraw(double amount);
}

interface InterestBearing {
  void addInterest();
}

class ChequingAccount extends Account {
  private double overdraftLimit;

  public ChequingAccount(double balance) {
    super(balance);
  }

  @Override
  public boolean withdraw(double amount) {
    throw new UnsupportedOperationException();
  }
}

class SavingsAccount extends Account implements InterestBearing {
  private double rate;

  public SavingsAccount(double balance) {
    super(balance);
  }

  @Override
  public boolean withdraw(double amount) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void addInterest() {
    throw new UnsupportedOperationException();
  }
}
```

### 2. Vehicle UML from Java

[Vehicle class diagram](../plantuml/exercises/vehicles-uml-starter.puml)

## Chapter 8 · Program specification

### 1. Library noun–verb analysis and UML

A <ins>library</ins> lets <ins>members</ins> borrow <ins>items</ins>. Each
<ins>item</ins> has a <ins>title</ins> and a unique <ins>catalogue number</ins>.
<ins>Books</ins> can be borrowed for <ins>three weeks</ins>. <ins>DVDs</ins> can
be borrowed for <ins>one week</ins>. Some <ins>items</ins> are reference-only and
cannot be borrowed at all. <ins>Members</ins> log in with a <ins>member
number</ins> and can place a <ins>hold</ins> on an <ins>item</ins> that is
currently on <ins>loan</ins>. <ins>Librarians</ins> can add new <ins>items</ins>
to the <ins>catalogue</ins> and can waive a <ins>member</ins>'s <ins>late fee</ins>.

The class candidates are `Library`, `Member`, `Item`, `Hold`, `Loan`,
`Librarian`, and `Catalogue`.

| Other noun or phrase | Representation |
| --- | --- |
| Title, catalogue number | `Item` attributes |
| Member number | `Member` attribute used for lookup |
| Book, DVD | Values of `ItemFormat`, since the format only changes the loan period in this specification |
| Three weeks, one week | Loan-period values for borrowable books and DVDs |
| Late fee | Amount stored on `Member` |

| Verb phrase | Responsibility |
| --- | --- |
| Lets members borrow items | `Member` requests a loan. `BorrowableItem` records it and calculates the due date from the item's loan period. |
| Cannot be borrowed | `ReferenceOnlyItem` inherits catalogue metadata. The borrowing operations are available through `Borrowable`, which `BorrowableItem` implements. |
| Log in with a member number | `Library` looks up the number among registered members. |
| Place a hold | `Member` submits the request. `BorrowableItem` checks for an active loan, creates the `Hold`, and retains it. |
| Is currently on loan | `BorrowableItem` determines this from its active `Loan` association. |
| Add new items to the catalogue | `Librarian` requests the addition. `Catalogue` enforces unique catalogue numbers and stores the item. |
| Waive a member's late fee | `Librarian` requests the waiver. `Member` clears the stored fee. |

`BorrowableItem` and `ReferenceOnlyItem` inherit the shared fields from
`Item`. The `Borrowable` interface expresses the operations that require a
lendable item. Members and librarians are both library users. Their specified
state and operations differ, so the diagram gives each role its own class.

[Library class diagram](../plantuml/exercises/library-uml-starter.puml)

### 2. Place a hold on an item that is currently on loan

1. `Library` looks up the member number among its registered `Member` objects.
2. `Library` asks `Catalogue` for the item by catalogue number. The selected
   `Item` is a `BorrowableItem` and supports `Borrowable`.
3. `Member` requests a hold from the selected `BorrowableItem`.
4. `BorrowableItem` checks its active `Loan`. The existing loan satisfies the
   condition for accepting the hold.
5. `BorrowableItem` creates a `Hold` associated with the requesting `Member`,
   stores it with the item's other holds, and returns it to the `Member`.

In this design, `BorrowableItem` answers `isOnLoan()` from its optional
active loan. Borrowing and hold placement can consult the same state directly.
A separate loan registry could answer by querying active loans by catalogue
number. A registry makes it easier to look up loans across the whole catalogue
or retain loan history, at the cost of an additional dependency when checking an
item. Either design can keep a single source of truth for active loans.

### 3. Reserve a study room

- **Primary actor** — Student
- **Preconditions** — The student is signed in and has selected a room, date,
  and time.
- **Trigger** — The student submits a reservation request.
- **Success outcome** — The system records a single reservation for the student
  and the selected room and time. The student sees a confirmation with those
  details.

1. The student submits the selected room, date, and time.
2. The system checks that the requested time is still available and records the
   reservation together with that check so overlapping requests cannot both succeed.
3. The system shows a confirmation with the room, date, and time.

**2a. The selected room has become unavailable.** The system informs the
student that the slot is unavailable and lets them select another room or time.
The request creates no reservation.

**2b. The selected time has already started.** The system informs the student
that the time has passed and lets them select a future time. The request
creates no reservation.

## Chapter 9 · Design principles

### Examples of SOLID in Java

| Java feature | Connection to SOLID |
| --- | --- |
| Calling the superclass constructor | The superclass initializes its own state and establishes its invariants. This supports substitutability when the subclass also preserves the superclass's behavioural contract. |
| Generics | A generic collection has one implementation for its storage and iteration rules. New element types can use that implementation without changes, an application of the Open–Closed Principle. |
| `private` | A class can enforce its invariants through a controlled public API and change its internal representation independently of callers. This supports encapsulation and makes it easier to keep responsibilities local. |
| Interface reference types | A high-level object can accept a small interface owned by the policy layer. Concrete implementations satisfy that contract, applying Dependency Inversion. A focused interface also supports Interface Segregation. |

### Which principle is violated?

`Report` violates the Single Responsibility Principle. Report formatting, file
storage, and email delivery each have their own reason to change. Keep generation
in `Report`, and put persistence and delivery in `ReportFileWriter` and
`ReportEmailer`, respectively.

## Chapters 10–11 · Layered and Clean Architecture

- A policy can be an entity method, a condition in a use case, or a dedicated
  class when the rule needs its own collaborators. A rule that blocks renewal
  while another member has a hold could be enforced by the renewal use case
  using information from the item.
- Event listeners are low-level because their inputs are UI events. Entities
  represent high-level policies because their rules come from the domain.
- A layer gives its callers a stable interface that hides lower-level
  implementation details. It lets layers be tested and changed independently.
  Clean Architecture directs source-code dependencies toward higher-level
  policies to protect those policies from changes in external details.
- The interactor calls the use case's output boundary, implemented by the
  presenter, and its data access interface, implemented by the data adapter.
  The controller calls an input boundary implemented by the interactor. These
  abstractions keep source-code dependencies pointed inward.
- The input boundary's execution method can return `void`. The interactor
  sends the outcome through the output boundary to the presenter.
- The main component can build the data adapter, view model, and presenter,
  inject the presenter and data adapter into the interactor, pass the interactor
  to the controller through the input boundary, and connect the controller and
  view model to the view.
- **SRP** gives the controller input translation, the interactor the use case,
  and the presenter output translation. **OCP** lets main substitute new data
  adapters. **LSP** requires those adapters to honour the data access contract.
  **ISP** gives each use case the boundary methods it needs. **DIP** lets the
  interactor depend on interfaces owned by the use case layer.

## Chapter 12 · Design patterns

| Pattern | Derivation from design principles |
| --- | --- |
| Simple Factory | Move construction into a separate component when the caller's responsibility is using the resulting object. This follows SRP and centralizes the choice of concrete type. |
| Abstract Factory | Give clients a creation interface and supply alternate factories that produce compatible objects. DIP and OCP let clients use a different family of objects through the same contract. |
| Builder | Separate the steps for assembling a product from the product's runtime responsibilities. This follows SRP and gives construction rules a single home. |
| Strategy | Extract a varying algorithm behind an interface. The context depends on that abstraction, so new algorithms can extend the system without editing the context (DIP and OCP). |
| Observer | Define a notification interface and let interested objects register through it. The publisher can support new listeners through the same contract (DIP and OCP). |
| Façade | Give clients a focused entry point to related subsystem operations. This separates subsystem coordination from each client's work (SRP) and limits what each client needs to know. |
| Adapter | Translate a legacy or third-party object's interface into the client's required contract. Adaptation has one home (SRP), and the client continues depending on its abstraction (DIP). |
