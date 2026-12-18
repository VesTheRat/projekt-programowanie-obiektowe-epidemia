package model;

import java.security.DEREncodable;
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

        //teraz dla jeszcze wiekszego bezpieczenstwa sprawdzenie wszytskich wartosci pod wzgledme poprawnosci i kopia defensywna
        Map<String, Double> initialStateCopy = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : initialState.entrySet()) {
            String key = entry.getKey();
            Double value = entry.getValue();
            if (key == null || key.isBlank()) {
                throw new InvalidParameterException("Initial state keys cannot be null or empty.");
            }
            if (!Double.isFinite(value) || value < 0 || value == null) {
                throw new InvalidParameterException("Initial state values must be non-negative finite numbers.");
            }
            initialStateCopy.put(key, value);
        }
        
        Map<String, Double> parametersCopy = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : parameters.entrySet()) {
            String key = entry.getKey();
            Double value = entry.getValue();
            if (key == null || key.isBlank()) {
                throw new InvalidParameterException("Parameter keys cannot be null or empty.");
            }
            if (!Double.isFinite(value) || value == null) {
                throw new InvalidParameterException("Parameter values must be non-negative finite numbers.");
            }
            parametersCopy.put(key, value);
        }


        this.population = population;
        this.durationDate = durationDate;
        this.timeStep = timeStep;
        this.initialState = Collections.unmodifiableMap(initialStateCopy);
        this.parameters = Collections.unmodifiableMap(parametersCopy);
    }

    public double getPopulation() {
        return population;
    }

    public double getDurationDate() {
        return durationDate;
    }

    public double getTimeStep() {
        return timeStep;
    }

    public Map<String, Double> getInitialState() {
        return initialState;
    }

    public Map<String, Double> getParameters() {
        return parameters;
    }

    public double getParameter(String name) {
        Double value = parameters.get(name);
        if (value == null) {
            throw new InvalidParameterException("Parameter key not found: " + name);
        }
        return value;
    }
}