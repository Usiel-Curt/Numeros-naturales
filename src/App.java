public class App {
    static int numerosNaturales(int num){
        if(num<=1)return num;
        return numerosNaturales(num-1) + num;
    }

    public static void main(String[] args) throws Exception {
        System.out.println(numerosNaturales(5));
    }
}
