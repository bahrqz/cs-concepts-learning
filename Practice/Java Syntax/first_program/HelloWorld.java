// Primer Hola Mundo siguiendo tutorial
/* package first_program;
 public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hola mundo!");
    }  
} */

//segunda parte del tutorial, la idea
// es hacerlo un poco más interactivo    
void main() {
   IO.println("Hola Mundo!");
   var name = IO.readln("Cuál es tu nombre? ");
   var age = IO.readln("Cuál es tu edad? ");
   IO.println("Hola " + name);
   IO.println("Tu edad es " + age);
}
