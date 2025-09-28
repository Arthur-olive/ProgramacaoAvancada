package com.meta;

import org.apache.xmlrpc.server.PropertyHandlerMapping;
import org.apache.xmlrpc.server.XmlRpcServer;
import org.apache.xmlrpc.webserver.WebServer;

public class ServidorRPC {

    private ServidorRPC() {
        try {
            WebServer ws = new WebServer(8185);
            XmlRpcServer servidor = ws.getXmlRpcServer();
            PropertyHandlerMapping phm = new PropertyHandlerMapping();
            phm.addHandler("Calc", Calculadora.class);
            servidor.setHandlerMapping(phm);
            ws.start();
            System.out.println("Servidor iniciado com sucesso!");
        } catch (Exception exception) {
            System.out.print("JavaServer: " + exception);
        }
    }

    public static void main(String[] args) {
        new ServidorRPC();
    }
}
