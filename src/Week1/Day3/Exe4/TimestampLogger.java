package Week1.Day3.Exe4;

public class TimestampLogger extends Logger{

    @Override
    void log(String message){
        super.log(message);
        System.out.println("[TimestampLogger]"+ System.currentTimeMillis());
    }

    public static void main(String[] args) {
        TimestampLogger logger = new TimestampLogger();
        logger.log("Obj");
    }
}
