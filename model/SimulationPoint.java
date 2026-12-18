package model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class SimulationPoint {
    private final double t;
    private final Map<String, Double> compartments;

    public SimulationPoint(double t, Map<String, Double> compartments) {
        if (Double.isNaN(t) || Double.isInfinite(t) || t < 0.0) {
            throw new IllegalArgumentException("Czas t musi być skończoną liczbą >= 0.");
        }
        Objects.requireNonNull(compartments, "Mapa kompartmentów nie może być null.");

        Map<String, Double> copy = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : compartments.entrySet()) {
            String key = Objects.requireNonNull(entry.getKey(), "Nazwa kompartmentu nie może być null.");
            Double value = entry.getValue();
            if (value == null || Double.isNaN(value) || Double.isInfinite(value) || value < 0.0) {
                throw new IllegalArgumentException("Niepoprawna wartość dla kompartmentu " + key + ": " + value);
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
