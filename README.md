# Small Library: Object-Oriented Design

A design for software that manages a small library's books, members, volunteers and loans. It covers analysis and design only, not a working program.

## Assumptions

- A fine is added when a late book is returned.
- A loan can be renewed on its due date, but not after.
- A volunteer can also be a member, so both link to one `Person`.

## 1. Nouns and verbs

### Nouns

| Candidate class | Its attributes |
| --- | --- |
| Library | books, members, volunteers, loans |
| Book (edition) | title, publication year, ISBN, authors |
| BookCopy (physical copy, damaged copy) | copy number, condition, place (section letter, shelf number) |
| CopyCondition | good, worn, damaged |
| Author | full name, country |
| Person | name, phone number, email, home address |
| Address | street, number, postal code, city |
| Member | member number, account, fines, amount owed |
| Volunteer | volunteer ID |
| Loan (loan transaction) | loan date, due date, return date, renewal, recording volunteer |

The limits (3 copies, 14 days, 7 days, $0.20, $5.00, $2.00) are constants.

| Irrelevant nouns | Why |
| --- | --- |
| neighborhood, cities, floors, shelves, desk | Background about places |
| paper records, paper cards, sticker | Physical items |
| software, program, operation, you | About the project itself |
| 4,000 books, everything, popular books | Scale or general description |
| Cannery Row, 1042-1044, C-14, Authors of Austria, reading month | Examples or events |
| time, days, day, Monday | Units or timing of the rules |
| anyone, people, phone calls | General wording or manual work |
| list of overdue loans | A query result, not stored |

### Verbs

| Verb | Method |
| --- | --- |
| manage, arrive | `addBook`, `addCopy`, `addVolunteer` |
| become a member, record details, receive a number | `registerMember` |
| note condition | `setCondition` |
| find by title or author | `findByTitle`, `findByAuthor` |
| run "Authors of X country" | `findAuthorsByCountry` |
| see if available, see where it sits | `findAvailableCopies`, `getLocation` |
| borrow, lend, cannot borrow | `lendCopy`, `canBorrow` |
| take back, come back, write down return date | `returnCopy` |
| renew | `renewLoan` |
| owe, add up, pay | `calculateFine`, `addFine`, `payFine` |
| see what a member has out | `getActiveLoans` |
| print overdue loans | `printOverdueList` |

| Irrelevant verbs | Why |
| --- | --- |
| hires, develop, describe | About the project |
| running, work, keep, track, would like, need | Background or wishes |
| have, own, is, has | Show relationships |
| put a sticker, keep aside, phone | Done by hand |
| lasts, is unique | Rules, not actions |

## 2. Class cards

| Class | Knows | Does | Works with |
| --- | --- | --- | --- |
| Library | all records | search, lend, return, renew, report | all main classes |
| Book | title, year, ISBN | list available copies | Author, BookCopy |
| BookCopy | number, condition, location | check availability | Book, Loan |
| Author | name, country | give details | Book |
| Person | name, phone, email | give contact details | Address |
| Member | number, amount owed | check limits, handle fines | Person, Loan |
| Volunteer | ID | record transactions | Person, Loan |
| Loan | dates, renewal | renew, close, calculate fine | BookCopy, Member, Volunteer |
| Address | street, number, postal code, city | format itself | Person |
| CopyCondition | GOOD, WORN, DAMAGED | limit values | BookCopy |

## 3. Data members and methods

```java
class Library {
    List<Book> books;
    List<Member> members;
    List<Volunteer> volunteers;
    List<Loan> loans;

    void addBook(Book book);
    void addCopy(Book book, BookCopy copy);
    void registerMember(Member member);
    void addVolunteer(Volunteer volunteer);
    List<Book> findByTitle(String title);
    List<Book> findByAuthor(String name);
    List<Author> findAuthorsByCountry(String country);
    List<BookCopy> findAvailableCopies(Book book);
    Loan lendCopy(BookCopy copy, Member member, Volunteer volunteer);
    BigDecimal returnCopy(BookCopy copy, Volunteer volunteer);
    boolean renewLoan(Loan loan, Volunteer volunteer);
    void printOverdueList(LocalDate today);
}

class Book {
    String isbn;
    String title;
    int publicationYear;
    List<Author> authors;
    List<BookCopy> copies;
}

class BookCopy {
    int copyNumber;
    CopyCondition condition;
    String location;          // e.g. "C-14"
    Loan currentLoan;         // null if not on loan

    boolean isAvailable();
    String getLocation();
    void setCondition(CopyCondition condition);
}

enum CopyCondition { GOOD, WORN, DAMAGED }

class Author {
    String fullName;
    String country;
}

class Person {
    String fullName;
    String phone;
    String email;
    Address address;
}

class Address {
    String street;
    String number;
    String postalCode;
    String city;
}

class Member {
    int memberNumber;
    Person person;
    BigDecimal amountOwed;
    List<Loan> loans;

    boolean canBorrow();      // under 3 loans and owes under $2.00
    List<Loan> getActiveLoans();
    void addFine(BigDecimal fine);
    void payFine(BigDecimal amount);
}

class Volunteer {
    int volunteerId;
    Person person;
}

class Loan {
    BookCopy copy;
    Member member;
    LocalDate loanDate;
    LocalDate dueDate;
    LocalDate returnDate;     // null while on loan
    boolean renewed;
    Volunteer lentBy;
    Volunteer renewedBy;
    Volunteer returnedTo;

    boolean isOverdue(LocalDate today);
    boolean renew(Volunteer volunteer, LocalDate today);
    void close(Volunteer volunteer, LocalDate today);
    BigDecimal calculateFine();
}
```

## 4. Relationships

```mermaid
classDiagram
    Library o-- "0..*" Book
    Library o-- "0..*" Member
    Library o-- "0..*" Volunteer
    Library o-- "0..*" Loan
    Book "0..*" --> "1..*" Author
    Book "1" *-- "1..*" BookCopy
    BookCopy ..> CopyCondition
    Loan "0..*" --> "1" BookCopy
    Member "1" -- "0..*" Loan
    Loan "0..*" --> "1..3" Volunteer
    Member "0..1" --> "1" Person
    Volunteer "0..1" --> "1" Person
    Person "1" *-- "0..1" Address
```

- **Composition** (`*--`): the part belongs to the whole, as a copy belongs to a book.
- **Aggregation** (`o--`): the library holds the records.
- **Association** (`--`, `-->`): one class uses or refers to another.
- **Dependency** (`..>`): a copy uses the condition type.
