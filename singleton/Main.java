package singleton;

public class Main {


    static void main(String[] args) {
        GestionnaireBD bd1,bd2;
        bd1=GestionnaireBD.getInstance();
        bd2=GestionnaireBD.getInstance();

        if (bd1 == bd2) System.out.print(true);
        else System.out.print(false);}

}
