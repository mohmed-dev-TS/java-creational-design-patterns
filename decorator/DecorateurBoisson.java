package decorator;

public abstract class DecorateurBoisson
{
    public Boisson boisson;
    public DecorateurBoisson (Boisson b){
        this.boisson =b;
    }
    public abstract  double cout();
    public abstract  String description();

}

