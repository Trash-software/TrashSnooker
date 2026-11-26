package trashsoftware.trashSnooker.fxml.drawing;

import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Label;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.text.Font;
import trashsoftware.trashSnooker.core.metrics.BallsGroupPreset;
import trashsoftware.trashSnooker.core.russian.RussianBall;
import trashsoftware.trashSnooker.core.snooker.SnookerBall;

public class RussianBallModel extends BallModel {
    
    public static final double NUMBER_SIZE_RATIO = 0.4;
    public static final double TEXTURE_RESOLUTION = 256;
    
    protected RussianBallModel(BallsGroupPreset preset, int value) {
        super(preset, preset != null && preset.isEquirectangular(value));

        PhongMaterial material;
        if (preset == null) material = loadDefaultMaterial(value);
        else material = loadPresetMaterial(preset, value);

        sphere.setMaterial(material);
    }

    @Override
    protected PhongMaterial loadDefaultMaterial(int value) {
        if (value == 0) {
            PhongMaterial material = new PhongMaterial();
            material.setDiffuseColor(RussianBall.russianColor(0));

            return material;
        }
        
        double width = Math.round(TEXTURE_RESOLUTION * Math.PI);
        Label label1 = new Label(String.valueOf(value));
        label1.setFont(new Font("Arial", TEXTURE_RESOLUTION * NUMBER_SIZE_RATIO));
        label1.setTextFill(Color.BLACK);

        Label label2 = new Label(String.valueOf(value));
        label2.setFont(new Font("Arial", TEXTURE_RESOLUTION * NUMBER_SIZE_RATIO));
        label2.setTextFill(Color.BLACK);
        label2.setTranslateX(width / 2);
        
        StackPane pane = new StackPane();
        pane.getChildren().addAll(label1, label2);
        
        pane.setBackground(new Background(new BackgroundFill(RussianBall.russianColor(value), 
                new CornerRadii(0), null)));
        pane.setPrefSize(width, TEXTURE_RESOLUTION);
        
        @SuppressWarnings("unused")
        Scene snapshotScene = new Scene(pane); // 需要放入临时 Scene 中以正确渲染样式
        WritableImage numberImage = pane.snapshot(new SnapshotParameters(), null);
        
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseMap(numberImage);
        
        return material;
    }
}
