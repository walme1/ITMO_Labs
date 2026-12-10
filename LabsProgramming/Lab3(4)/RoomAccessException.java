public class RoomAccessException extends Exception{
    private final String reason;
    
    public RoomAccessException(String reason) {
        this.reason = reason;
    }
    @Override
    public String getMessage() {
        return this.reason;
    } 
}
