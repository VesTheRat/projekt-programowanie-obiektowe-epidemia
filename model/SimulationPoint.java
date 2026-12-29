package model;

import exception.InvalidParameterException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class SimulationPoint {
    private final double t;
    private final Map<String, Double> compartments;

    public SimulationPoint(double t, Map<String, Double> compartments) {
        if (!Double.isFinite(t) || t < 0.0) {
            throw new InvalidParameterException("t", "Czas t musi być skończoną liczbą >= 0.");
        }
        if (compartments == null || compartments.isEmpty()) {
            throw new InvalidParameterException("compartments", "Mapa kompartmentów nie może być null ani pusta.");
        }

        Map<String, Double> copy = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : compartments.entrySet()) {
            String key = entry.getKey();
            Double value = entry.getValue();
            if (key == null || key.isBlank()) {
                throw new InvalidParameterException("compartments", "Nazwa kompartmentu nie może być pusta.");
            }
            if (value == null || !Double.isFinite(value) || value < 0.0) {
                throw new InvalidParameterException(key, "Wartość kompartmentu musi być skończoną liczbą >= 0.");
            }
            copy.put(key, value);
        }

        this.t = t;
        this.compartments = Collections.unmodifiableMap(copy);
    }

    public double getT() {
        return t;
    }

    public Map<String, Double> getCompartments() {
        return compartments;
    }

    public double getCompartment(String name) {
        return compartments.getOrDefault(name, 0.0);
    }

    public double getTotal() {
        double sum = 0.0;
        for (double v : compartments.values()) {
            sum += v;
        }
        return sum;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SimulationPoint that)) return false;
        return Double.compare(that.t, t) == 0 && compartments.equals(that.compartments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(t, compartments);
    }

    @Override
    public String toString() {
        return "SimulationPoint{t=" + t + ", compartments=" + compartments + "}";
    }
}