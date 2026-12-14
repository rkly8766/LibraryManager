PERSONAL LIBRARY MANAGER

NAME: Kristopher Lee J. Ludivese Jr.
SECTION: G8

DESCRIPTION:

A desktop app built with Java Swing that lets a user add, view, search, edit, borrow/return and delete books in a personal collection.

FEATURES:
-View all items in a table (ID, title, author, year, genre, status)
-Add a book through a form (text fields and a genre drop-down)
-Edit or delete the selected row (delete asks for confirmation)
-Search by title or author, with a Clear button
-Borrow and return (asks for the borrower's name)
-Input validation: title and author cannot be empty, year must be a whole number from 1450 to the current year
-Select a row to see its details in the side panel (and to edit it in the form)
-Dark theme with a banner, cover and scene image
-Click a column header to sort

HOW TO RUN: 
1.Open the project in IntelliJ IDEA (JDK 17 or newer).
2.Open src/com/library/Main.java.
3.Click the green Run icon next to main.
CREDITS:
The banner, cover and scene images are artwork from Fear & Hunger 2: Termina. The artwork belongs to its creator and is used here only for a school project. No ownership is claimed.

SCREENSHOT:
![ss](docs/screenshot.png)

UML CLASS DIAGRAM
![UML](docs/uml.png)

REFLECTION:

The hardest part for me was the window layout, I thought it would be easy but getting everything to fit took longer than expected. I had to divide the window into smaller panels and use different layouts for each one, using BorderLayout for the main window, GridLayout for the form and buttons, and FlowLayout for the search bar. I also had to resize the images so they wouldn't affect the other components. Luckily i've had some experience before with some figma projects.

One thing I learned was how useful inheritance is. Both Book and Magazine share an ID, title, year, and borrowing methods, so I just put those in LibraryItem and made the other two extend it. This way I don't need to repeat the same code, and each class only needs its own additional details.

For abstraction, LibraryItem is an abstract class that can't be instantiated on its own, it also requires Book and Magazine to implement their own getDetails() method.

Inheritance is used when Book and Magazine get their common attributes and methods from LibraryItem.

For encapsulation, I made the fields private and added validation to setters like setTitle() and setYear() to prevent invalid values.

Polymorphism is when I click a row, getDetails() runs and Java picks the right version for that object. Book and Magazine both have one, but the app only creates Books so far, so that's the one you see.

For the last one, I used an interface called Borrowable which contains borrow(), returnItem(), and isBorrowed(), LibraryItem implements it so both Book and Magazine can use the same methods.

I also forgot to commit regularly, pretty much just kept running the project until it worked and committed afterward, which was the same mistake I made with my last portfolio website project. 