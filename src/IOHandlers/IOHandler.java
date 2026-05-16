package IOHandlers;

public interface IOHandler {
    String getName();
    void outputString(String prompt);
    String getString(String prompt);
}
