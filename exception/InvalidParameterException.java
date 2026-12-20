/**
 * Błąd walidacji – rzucany dla niepoprawnych parametrów modelu, konfiguracji lub stanu symulacji.
 */

package exception;

public class InvalidParameterException extends SimulationException {
    private final String parameterName;

    public InvalidParameterException(String message) {
        super(message);
        this.parameterName = null;
    }

    public InvalidParameterException(String parameterName, String message) {
        super("Nieprawidłowy parametr: " + parameterName + ". " + message);
        this.parameterName = parameterName;
    }
    
    public String getParameterName() {
        return parameterName;
    }

}
