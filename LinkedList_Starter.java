public class LinkedList_Starter {
    
    // Student class
    static class Student {
        private String name;
        private String studentId;
        private double gpa;
        
        Student(String name, String studentId, double gpa) {
            this.name = name;
            this.studentId = studentId;
            this.gpa = gpa;
        }
        

        public String getname() {
            return name;
        }

        public String getStudentId() {
            return studentId;
        }

        public double getGpa() {
            return gpa;
        }
        
        public void setName(String name) {
            this.name = name;
        }

        public void setStudentId(String studentId) {
            this.studentId = studentId;
        }

        public void setGpa(double gpa) {
            this.gpa = gpa;
        }
        
        @Override
        public String toString() {
            return "Name: " + name + " studentId " + studentId + " gpa " + gpa;
        }
    }
    // Node class for linked list
    static class Node {
        Student student;
        Node next;
        

        Node(Student student, Node next) {
            this.student = student;
            this.next = next;
        }
    }
    
    // StudentLinkedList class
    static class StudentLinkedList {
        private Node head;
        private int size;
        
        public StudentLinkedList() {
            this.head = null;
            this.size = 0;
        }
        
    
        public void append(Student student) {
                // Add student to the end of the list
                Node newNode = new Node(student, null);

                // If list is empty
                if (head == null) {
                    head = newNode;
                } else {
                    Node current = head;

                    // Move to the last node
                    while (current.next != null) {
                        current = current.next;
                    }

                    // Attach the new node at the end
                    current.next = newNode;
                }

                size++;
            }
        
    
        public void prepend(Student student) {
            // Add student to the beginning of the list
            Node newNode = new Node(student, head);
            head = newNode;
            size++;
        }
        

        public boolean delete(String studentId) {
            // Remove student by ID, return true if found and removed
            Node current = head;
            Node previous = null;

            while (current != null) {
                if (current.student.getStudentId().equals(studentId)) {

                    // If deleting the head
                    if (previous == null) {
                        head = current.next;
                    } else {
                        previous.next = current.next;
                    }

                    size--;
                    return true;
                }

                previous = current;
                current = current.next;
            }
            return false;
        }
        

        public Student find(String studentId) {
            // Find and return student by ID, or null if not found
            Node current = head;

            while (current != null) {
                if (current.student.getStudentId().equals(studentId)) {
                    return current.student;
                }
                current = current.next;
            }
            return null;
        }
        

        public void printAll() {
            // Print all students in the list
            Node current = head;

            while (current != null) {
                System.out.println(current.student);
                current = current.next;
            }
        }
        

        public double getAverageGPA() {
            // Calculate and return the average GPA
            if (head == null) {
            return 0.0;
        }
         Node current = head;
         double total = 0.0;
         int count = 0;

         while (current != null) {
            total += current.student.getGpa();
            count++;
            current = current.next;
         }

         return total / count;
        }
        

        public int getSize() {
            // Return the number of students
            return size;
        }
    }
    
    // Test your implementation here
    public static void main(String[] args) {
      
        StudentLinkedList list = new StudentLinkedList();
        
        Student s1 = new Student("Alice", "S001", 3.8);
        Student s2 = new Student("Bob", "S002", 3.2);
        Student s3 = new Student("Charlie", "S003", 3.9);
       
        list.append(s1);
        list.append(s2);
        list.prepend(s3);

        list.printAll();

        System.out.println("Size: " + list.getSize());
        System.out.println("Average GPA: " + list.getAverageGPA());

        Student found = list.find("S002");
        System.out.println("Found: " + found);

        list.delete("S001");
        list.printAll();

        System.out.println("Lab 1: Student Roster Using Linked Lists");
        System.out.println("Complete the TODO items above!");
    }
}