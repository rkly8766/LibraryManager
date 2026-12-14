# Personal Library Manager

**Name:** (your name)
**Section:** (your section)

## Description
(2 to 3 sentences: what the app does and who it is for.)

A desktop app built with Java Swing that lets a user add, view, search, edit, borrow/return and delete books in a personal collection.

## Features
- View all items in a table (ID, title, author, year, genre, status)
- Add a book through a form (text fields and a genre drop-down)
- Edit or delete the selected row (delete asks for confirmation)
- Search by title or author, with a Clear button
- Borrow and return (asks for the borrower's name)
- Input validation: title and author cannot be empty, year must be a whole number from 1450 to the current year
- Select a row to see its details in the side panel (and to edit it in the form)
- Dark theme with a banner, cover and scene image
- Click a column header to sort

## How to Run
1. Open the project in IntelliJ IDEA (JDK 17 or newer).
2. Open `src/com/library/Main.java`.
3. Click the green Run icon next to `main`.

## Credits
The banner, cover and scene images are artwork from Fear & Hunger 2: Termina. The artwork belongs to its creator and is used here only for a school project. No ownership is claimed.

## Screenshot
![App screenshot](docs/screenshot.png)

## UML Class Diagram
![UML diagram](docs/uml.png)

## Reflection
(About 300 words, in your own words. Use these prompts and delete this list when you are done.)

1. **What was the hardest part?** (Example start: "The part I struggled with most was ... because ...")
2. **What did I learn?** (Example start: "Before this project I did not know ... Now I can ...")
3. **Where did I use each OOP principle?**
   - Abstraction: (which class is abstract, and what does it force the subclasses to do?)
   - Inheritance: (which classes extend which, and what do they reuse?)
   - Encapsulation: (what is private, and which setters reject bad values?)
   - Polymorphism: (where is `getDetails()` called, and why does it work for both Book and Magazine?)
   - Interface: (which interface did I use, and which class implements it?)
4. **What would I improve next?** (Example start: "If I had more time I would ...")
