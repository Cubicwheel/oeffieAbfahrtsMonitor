package org.example.busuhrserver.serverComponent;

public class OeffiGeneral {

    String diva;
    String name;
    String towards;

    public OeffiGeneral(String diva, String name, String towards) {
        this.diva = diva;
        this.name = name;
        this.towards = towards;

    }
    public OeffiGeneral(String diva){
        this.diva = diva;
        this.name = null;
        this.towards = null;
    }



}

