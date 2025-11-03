public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca un número entero positvo: ");
        long num=Long.parseLong(System.console().readLine());
        long aux=num;
        int digito;
        int pares=0;
        int impares=0;
        while (aux>0){
            digito=(int)aux%10;
            if (digito%2==0)
                pares++;
            else
                impares++;
            aux/=10;
        }
        System.out.printf("El %d contiene %d dígitos pares y %d dígitos impares.",num,pares,impares);
    }
}
