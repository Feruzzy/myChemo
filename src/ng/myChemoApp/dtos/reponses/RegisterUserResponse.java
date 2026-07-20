package ng.myChemo.dtos.reponses;

public class RegisterUserResponse {
    private String message;

    public RegisterUserResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
