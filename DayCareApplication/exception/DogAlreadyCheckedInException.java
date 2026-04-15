package exception;

public class DogAlreadyCheckedInException extends RuntimeException{
    public DogAlreadyCheckedInException(String message){
        super(message);
    }
}
