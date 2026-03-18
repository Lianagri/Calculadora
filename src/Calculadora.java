public class Calculadora {

    public int suma(int n1, int n2){
        return n1+n2;
    }

    public  int rest(int n1, int n2){
        return n1-n2;
    }

    public int multiplicar(int n1, int n2){
        return n1*n2;
    }
    public double dividir(int n1, int n2){
        double res = 0;

        try{
          res = n1 / n2;

        }catch(ArithmeticException e) {
            System.out.println("Hay error" + e.getMessage());
        }

        return res;
    }

    public int potencia(int n1, int n2){
        return (int) Math.pow(n1,n2);
    }

    public double raiz(int n1){
        return Math.sqrt(n1);
    }
}
