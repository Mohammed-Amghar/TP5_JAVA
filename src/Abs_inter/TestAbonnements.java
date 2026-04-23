package Abs_inter;
public class TestAbonnements {
    public static void main(String[] args) {
        AbonnementVideo video = new AbonnementVideo("Netflix", 50, 4, true, true);
        AbonnementMusique musique = new AbonnementMusique("Spotify", 30, 2, 15, true);
        AbonnementJeux jeux = new AbonnementJeux("GamePass", 40, 3, 30, 50);
        System.out.println("vedio");
        video.afficherInfos();
        System.out.println("Cout: " + video.calculerCoutMensuel());
        System.out.println("Score: " + video.calculerScoreSatisfaction());
        System.out.println("musique");
        musique.afficherInfos();
        System.out.println("Cout: " + musique.calculerCoutMensuel());
        System.out.println("Score: " + musique.calculerScoreSatisfaction());
        System.out.println("jeux");
        jeux.afficherInfos();
        System.out.println("Cout: " + jeux.calculerCoutMensuel());
        System.out.println("Score: " + jeux.calculerScoreSatisfaction());
        Reducible[] reducibles = { (Reducible) video, (Reducible) musique };
        System.out.println("reduction");
        for(Reducible r : reducibles) {
            System.out.println("20%: " + r.appliquerReduction(20));
            System.out.println("50%: " + r.appliquerReduction(50)); 
        }
    }
}