package logging;

public interface ErrorLogger {

    void info(String context, String message); //informacyjny komunikat

    void warn(String context, String message); //ostrzeżenie

    void error(String context, String message); //błąd

    void error(String context, String message, Throwable cause); //błąd z powiązanym wyjątkiem
}
