package builder;

public abstract  class ConstructeurOrdinateur  {

        protected Ordinateur ordinateur ;
        public void reinitialiser(){};
        public void definirProcesseur(String p){
            ordinateur.setProcesseur(p);
        }
        public void definirRam(int r ){
            ordinateur.setRam(r);
        }
        public void definirDisque(int d){
            ordinateur.setDisqueDur(d);
        }
        public void definirCarteGraphique(String c){
            ordinateur.setCarteGraphique(c);
        }
        public abstract Ordinateur construire();


}
