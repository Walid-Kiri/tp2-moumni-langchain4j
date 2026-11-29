package ht.fds.mbds.moumni.meteo;

public class TestMeteo {

    public static void main(String[] args) {
        MeteoTool outil = new MeteoTool();

        double latitude = 34.02;
        double longitude = -6.84;
        int nbJoursDebut = 0;
        int nbJours = 3;

        boolean pluiePrevue = outil.isPluiePrevue(
                latitude, longitude, nbJoursDebut, nbJours
        );

        System.out.println("Pluie prévue à Rabat sur les 3 jours : " + pluiePrevue);
    }
}