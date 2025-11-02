package DesignPattern;

public class Singleton {

    private Singleton(){}

    private static Singleton s;

    public   static Singleton getObject(){

       synchronized (Singleton.class) {
           if(s==null)
           {
               s= new Singleton();
           }
       }


         return s;

    }




}
