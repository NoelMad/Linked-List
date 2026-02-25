---
1. Project Description

This program implements a student roster system using a singly linked list in Java.
Instead of using built-in data structures like ArrayList, the program manually creates and manages a linked list using nodes.

Each node stores a Student object and a reference to the next node in the list.

The program demonstrates how linked lists work, including inserting, deleting, searching, and traversing nodes.

---

2. Features Implemented

The following methods were implemented in the StudentLinkedList class:

append(Student student)
Adds a student to the end of the linked list.

prepend(Student student)
Adds a student to the beginning of the linked list.

delete(String studentId)
Removes a student from the list using their student ID.

find(String studentId)
Searches for a student in the list and returns the student object.

printAll()
Prints all students currently in the linked list.

getAverageGPA()
Calculates the average GPA of all students in the list.

getSize()
Returns the number of students stored in the linked list.

---

3. Classes in This Program

Student
Stores student information including:

* Name
* Student ID
* GPA

Node
Represents a node in the linked list.
Each node contains:

* A Student object
* A reference to the next node

StudentLinkedList
Manages the linked list operations such as adding, removing, and searching students.

LinkedList_Starter
Contains the main method used to test the program.

---

4. How the Linked List Works

The linked list stores data in nodes that are connected together.

Example:

Head → Student1 → Student2 → Student3 → null

Each node points to the next node until the end of the list is reached.

---

5. Time Complexity

Append to end: O(n)
Prepend to beginning: O(1)
Delete student: O(n)
Find student: O(n)
Print list: O(n)

---

6. How to Run the Program

7. Compile the program:
   javac LinkedList_Starter.java

8. Run the program:
   java LinkedList_Starter

---

7. Example Output

Lab 1: Student Roster Using Linked Lists
Name: Alice studentId S001 gpa 3.8
Name: Bob studentId S002 gpa 3.2
Name: Charlie studentId S003 gpa 3.9

Size: 3
Average GPA: 3.63

---

8. What I Learned

This assignment helped me understand:

* How linked lists work internally
* How nodes connect to each other
* How to traverse a linked list
* The difference between O(1) and O(n) operations
