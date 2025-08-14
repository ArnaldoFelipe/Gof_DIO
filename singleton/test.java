package singleton;
public class test {
    public static void main(String[] args) {
        Singleton objeto = Singleton.getInstancia();
        objeto = Singleton.getInstancia();

        System.out.println(objeto);
        System.out.println(objeto);
    }
}
