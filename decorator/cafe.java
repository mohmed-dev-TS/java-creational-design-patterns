package decorator;

public class cafe implements  Boisson{
    public  String nom ;
    public double prix;
    public String description (){
        return "nom :"+nom + " prix :"+prix;
    }
    public double cout(){
        return prix;
    }

}
