package Observer;

import java.util.*;

public class PublicationNotes {
  List<Observateur> observateurs = new ArrayList<Observateur>();
  String module;
  public void  ajouterObservateur (Observateur o){
    this.observateurs.add(o);
  }
  public void supprimerObservateur(Observateur o ){
    this.observateurs.remove(o);
  }
  public  void notifierObservateur (String m){
    for (Observateur obs : observateurs) {
      obs.actualiser(m);
      
    }
  }
  public void publierNote(String nom , double note  ){
    this.notifierObservateur("nom : "+nom +", note : " + note);

  }
  
}
