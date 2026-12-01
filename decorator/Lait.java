package decorator;

public class Lait extends  DecorateurBoisson{

    public double supplement ;

    public Lait(Boisson b) {
        super(b);
    }

    public double cout(){
        return this.boisson.cout()+this.supplement;
    }

    public String description() {
        return boisson.description() + " avec lait , prix Total :  "+ this.cout();
    }

}
