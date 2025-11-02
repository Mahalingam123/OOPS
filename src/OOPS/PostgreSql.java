package OOPS;

public class PostgreSql implements Connection {

    @Override
    public void connect() {
        System.out.println("Pg Connected");
    }  //Overriding
}

