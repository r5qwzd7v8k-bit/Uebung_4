package h2;


public class h2_main {
public static void main(String[] args) {

int input = 11; 
boolean x, y, a, b, c;


x = (input == 10);

y = (input == 1);


a = x && y;


boolean E3 = x != y; 
b = x || E3;


c = x ^ y; 

System.out.println("--- Input: " + input + " ---");
System.out.println("x: " + x);
System.out.println("y: " + y);
System.out.println("a: " + a);
System.out.println("b: " + b);
System.out.println("c: " + c);
}
}