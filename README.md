# Team member
22500698 조현웅

# Title of the project
Review management System

# Youtube Link
https://www.youtube.com/watch?v=TdJxexxmVTw

# Class and Interface UML Diagram
[./teamproject/pdf/자바 프로그래밍_UML.pdf]

# the description of it within one paragraph
The project is review management system where users can create, read, update, and delete reviews.

[ User -> Management -> Review List ]

# Captures

[capture1] : The default screen that appears when the program is launched

[capture2] : The menu lists displayed within the program

[capture3] : You can see that each menu item can be selected, modified, or deleted

[capture4] : The final confirmation popup that appears when the delete button is pressed

[capture5] : Returns to the default screen after deletion.

[capture6] : The screen for selecting a single item to edit in the review content

[capture7] : The default screen showing the updated version after the review content has been modified

# User Guide
Run `java *.java` in `teamproject/src` followed by `java Main`. When the window opens, enter the menu name, price (an integer greater than or equal to 0), star rating (1–5), and customer review into the input form, and register the review by clicking [Add].

To edit or delete, first click a row in the table, then click [Edit] or [Delete], and you can clear the form by clicking [Clear Input].

If you violate the input rules or do not select a row, a warning window will appear. Upon execution, three sample reviews are automatically registered, and the data is stored only in memory and disappears upon termination.