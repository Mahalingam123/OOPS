package OOPS;

public class MainClass {
    void main()
    {
       Connection pgsql=new PostgreSql();  // type casting

       Connection mySql=new MySql();  //type casting

       Application a=new Application(pgsql);

       Application mysql=new Application(mySql);

       a.start();

       mysql.start();



    }
}
