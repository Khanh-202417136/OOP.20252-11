package virus;

import java.net.URL;

import virus.envelopedvirus.Covid19;
import virus.envelopedvirus.HivVirus;
import virus.nonenvelopedvirus.AdenoVirus;
import virus.nonenvelopedvirus.PolioVirus;

public class VirusFactory {

    public static Virus create(String virusName) {
        switch (virusName) {
            case "HIV":   return createHIV();
            case "Covid": return createCovid();
            case "Adeno": return createAdeno();
            case "Polio": return createPolio();
            default:
                throw new IllegalArgumentException("Unknown virus: " + virusName);
        }
    }
    private static String getImagePath(String filename) {
        URL url = VirusFactory.class.getClassLoader()
                      .getResource("virus_preview_images/" + filename);
        return url != null ? url.toExternalForm() : null;
    }
    private static Virus createHIV() {
        return new HivVirus("HIV",
            getImagePath("preview_hiv.png"),
            VirusElement.createVirusComponent("HIV/acidNucleic"),
            VirusElement.createVirusComponent("HIV/capsid"),
            VirusElement.createVirusComponent("HIV/lipidBilayer"),
            VirusElement.createVirusComponent("HIV/glycoProtein"),
            VirusElement.createVirusComponent("HIV/tat"),
            VirusElement.createVirusComponent("HIV/integrase"),
            VirusElement.createVirusComponent("HIV/reverseTranscriptase"),
            VirusElement.createVirusComponent("HIV/proteinMatrix")
        );
    }
    private static Virus createCovid() {
        return new Covid19("Covid",
            getImagePath("preview_covid19.png"),
            VirusElement.createVirusComponent("Covid/acidNucleic"),
            VirusElement.createVirusComponent("Covid/capsid"),
            VirusElement.createVirusComponent("Covid/lipidBilayer"),
            VirusElement.createVirusComponent("Covid/glycoProtein"),
            VirusElement.createVirusComponent("Covid/eProtein"),
            VirusElement.createVirusComponent("Covid/mProtein")
        );
    }
    private static Virus createAdeno() {
        return new AdenoVirus("Adeno",
            getImagePath("preview_adeno.png"),
            VirusElement.createVirusComponent("Adeno/acidNucleic"),
            VirusElement.createVirusComponent("Adeno/capsid"),
            VirusElement.createVirusComponent("Adeno/hexon"),
            VirusElement.createVirusComponent("Adeno/fiber"),
            VirusElement.createVirusComponent("Adeno/pentonBase")
        );
    }
    private static Virus createPolio() {
        return new PolioVirus("Polio",
            getImagePath("preview_polio.png"),
            VirusElement.createVirusComponent("Polio/acidNucleic"),
            VirusElement.createVirusComponent("Polio/capsid"),
            VirusElement.createVirusComponent("Polio/vp1"),
            VirusElement.createVirusComponent("Polio/vp2"),
            VirusElement.createVirusComponent("Polio/vp3"),
            VirusElement.createVirusComponent("Polio/vp4")
        );
    }
}