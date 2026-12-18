import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class SimulationConfig {

    private final double population; //niemodyfikowalna zmienna opisujaca liczbe osob w symulacji 
    private final double durationDate; //niemodyfikowalna zmienna opisujaca czas trwania symulacji
    private final double timeStep; //niemodyfikowalna zmienna opisujaca krok czasowy symulacji
    
    public SimulationConfig(double population, double durationDate, double timeStep) {
        this.population = population;
        this.durationDate = durationDate;
        this.timeStep = timeStep;
    }


}