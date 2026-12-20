/**
 * Bazowy wyjątek aplikacji – wspólny przodek wszystkich błędów domenowych symulatora.
 */

package exception;

//Extends RuntimeException zeby dało się rzucać wyjątki w dowolnym miejscu bez konieczności deklarowania ich w sygnaturze metody
public class SimulationException extends RuntimeException {
    public SimulationException(String message) {
        super(message);
    }
    //super - dziedzczenie konstruktora z klasy nadrzędnej (RuntimeException) z parametrem message
    
    public SimulationException(String message, Throwable cause) {
        super(message, cause);
    }
    
}

