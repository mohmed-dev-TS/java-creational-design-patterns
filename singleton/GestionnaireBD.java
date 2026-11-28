package singleton;

public class GestionnaireBD  {
    private String url,utilisiteur;
    private boolean connecte =false;
    static GestionnaireBD instante ;
    private GestionnaireBD(){};
    public static  GestionnaireBD getInstance(){
        if (instante == null) {
            instante =  new GestionnaireBD();
        return instante;
        }
        return instante ;
    }
    public void connecter (){
        connecte = true;
        System.out.print("la base de donner a etait bien connectée");
    };
    public void deconnecter (){
        connecte = false ;
        System.out.print("la base de donner a etait bien deconnectée");

    };

    public void executeRequest (String r){



    };
    public boolean estConnecte(){return connecte;};

}