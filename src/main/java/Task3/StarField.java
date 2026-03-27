package Task3;

public class StarField {
    private int visibleStars;
    private double averageBrightness;
    private double darknessLevel;

    public StarField(int visibleStars, double averageBrightness, double darknessLevel) {
        this.visibleStars = visibleStars;
        this.averageBrightness = averageBrightness;
        this.darknessLevel = darknessLevel;
    }

    public boolean isIncrediblyBright() {
        return sparkleIndex() > 0.9;
    }

    public String describe() {
        if (isIncrediblyBright()) {
            return "черную пустоту, усеянную невероятно яркими светящимися точками";
        }
        return "темное пространство со звездами";
    }

    public double sparkleIndex() {
        return visibleStars * averageBrightness / Math.max(darknessLevel, 0.1);
    }
}