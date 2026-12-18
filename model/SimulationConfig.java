package simulator.model;

import java.security.InvalidParameterException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class SimulationConfig {

    private final double population; //niemodyfikowalna zmienna opisujaca liczbe osob w symulacji 
    private final double durationDate; //niemodyfikowalna zmienna opisujaca czas trwania symulacji
    private final double timeStep; //niemodyfikowalna zmienna opisujaca krok czasowy symulacji
    private final Map<String, Double> initialState; //niemodyfikowalna mapa przechowujaca konfiguracje symulacji
    private final Map<String, Double> parameters; //niemodyfikowalna mapa przechowujaca parametry symulacji

    public SimulationConfig(
        double population, 
        double durationDate, 
        double timeStep,
        Map<String, Double> initialState,
        Map<String, Double> parameters) {

        if (!Double.isFinite(population) || population <= 0) {
            throw new InvalidParameterException("Population must be a positive finite number.");
        }
        if (!Double.isFinite(durationDate) || durationDate <= 0) {
            throw new InvalidParameterException("Duration date must be a positive finite number.");
        }
        if (!Double.isFinite(timeStep) || timeStep <= 0 || timeStep > durationDate) {
            throw new InvalidParameterException("Time step must be a positive finite number and less than or equal to duration date.");
        }
        if (initialState == null || initialState.isEmpty()) {
            throw new InvalidParameterException("Initial state map cannot be null or empty.");
        }
        if (parameters == null || parameters.isEmpty()) {
            throw new InvalidParameterException("Parameters map cannot be null or empty.");
        }

        this.population = population;
        this.durationDate = durationDate;
        this.timeStep = timeStep;
        this.initialState = Collections.unmodifiableMap(new LinkedHashMap<>(initialState));
        this.parameters = Collections.unmodifiableMap(new LinkedHashMap<>(parameters));
    }


}