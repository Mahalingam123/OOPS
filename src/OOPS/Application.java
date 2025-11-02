package OOPS;

public class Application {

    Connection n;

    Application(Connection n)
    {
        this.n=n;
    }

    public void start()
    {
        n.connect();
    }

}
