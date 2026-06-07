package controller;

import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import virus.Virus;

public class CovidAttackProcessController extends InfectionProcessController {

    public CovidAttackProcessController(Virus virus) {
        super(virus);
    }

    @Override
    protected void handleStep2Animation() {
        // 1. Membrane nhiễm bệnh hoàn toàn (state = 2)
        cell.getMembrane().setInfectionState(2);

        // 2. Bỏ ảnh glycoProtein của virus đi
        if (virus.getFields().containsKey("glycoProtein")) {
            virus.getFields().get("glycoProtein").setVisible(false);
        }

        // 3. Cho virus di chuyển chạm nhẹ vào nhân
        TranslateTransition t2 = new TranslateTransition(Duration.seconds(2), virus);
        t2.setByX(120); 
        t2.setByY(0);

        t2.setOnFinished(e -> {
            // 4. Khi chạm xong, nhân ở trạng thái đang nhiễm (state = 1)
            cell.getNucleus().setInfectionState(1);
            
            // Bỏ ảnh capsid của virus đi
            if (virus.getFields().containsKey("capsid")) {
                virus.getFields().get("capsid").setVisible(false);
            }
        });
        
        t2.play();
    }

    @Override
    protected void handleStep3Animation() {
        // 1. Cho virus di chuyển hẳn vào trong nhân
        TranslateTransition t3 = new TranslateTransition(Duration.seconds(1.5), virus);
        t3.setByX(80); 
        
        t3.setOnFinished(e -> {
            // 2. Nhân bị nhiễm hoàn toàn (state = 2)
            cell.getNucleus().setInfectionState(2);
        });
        
        t3.play();
    }
}