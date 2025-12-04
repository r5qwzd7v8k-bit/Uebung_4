package h3;



public class h3_main {
public static void main(String[] args) {

float celsiusFloat = 14.2f;
double celsiusDouble = 14.2;

float fahrenheitFloat;
double fahrenheitDouble;


fahrenheitFloat = celsiusFloat * (9.0f / 5.0f) + 32.0f;


fahrenheitDouble = celsiusDouble * (9.0 / 5.0) + 32.0;


System.out.println("--- Temperaturkonvertierung ---");
System.out.println("Startwert Celsius: 14.2");
System.out.println("----------------------------------------");

System.out.println("Ergebnis (float): " + fahrenheitFloat + " F");
System.out.println("Ergebnis (double): " + fahrenheitDouble + " F");


}
}