/**
 * Błąd operacji wejścia/wyjścia – rzucany przy problemach z zapisem lub odczytem plików (CSV, JSON).
 */

package exception;

public class SimulationIOException extends SimulationException {
    private final String filePath; //zapamietuje sciezke pliku w ktorym wystapil blad IO, moze byc null jesli nie dotyczy konkretnego pliku

    public SimulationIOException(String message) {
        super(message);
        this.filePath = null;
    }

    public SimulationIOException(String message, Throwable cause) {
        super(message, cause);
        this.filePath = null;
    }

    public SimulationIOException(String filePath, String message, Throwable cause) {
        super("Błąd operacji wejścia/wyjścia dla pliku: " + filePath + ". " + message, cause);
        this.filePath = filePath;
    }
    
    public String getFilePath() {
        return filePath;
    }
}
