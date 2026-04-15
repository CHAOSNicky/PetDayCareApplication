package exception;

public class DogNotCheckedInException extends RuntimeException{
    public DogNotCheckedInException(String message){
        super(message);
    }
}
