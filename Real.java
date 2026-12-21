import java.io.*;

class Table {
int seats = 1;
public synchronized void accessTheNote(String name) {
if (seats > 0) {
System.out.println(name + " booking ticket...");
try {
Thread.sleep(1000);
}
catch (InterruptedException ex) {
}
seats--;
System.out.println(name + " ticket booked successfully");
}
else {
System.out.println(name + " No seats available");
}
}
}
class Student1 extends Thread {
public Table tb1;
public void run() {
tb1.accessTheNote("Student 1");
}
}
class Student2 extends Thread {
public Table tb1;
public void run() {
tb1.accessTheNote("Student 2");
}
}
class Real {
public static void main(String[] args) {

Table t1 = new Table();

Student1 s1 = new Student1();
Student2 s2 = new Student2();

s1.tb1 = t1;
s2.tb1 = t1;

s1.start();
s2.start();
}
}