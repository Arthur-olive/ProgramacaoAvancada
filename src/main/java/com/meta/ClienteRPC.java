package com.meta;

import org.apache.xmlrpc.client.XmlRpcClient;
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl;
import java.net.URL;

public class ClienteRPC {

    private static final String URL_SERVIDOR = "http://localhost:8185";
    private XmlRpcClient cliente;

    public ClienteRPC() {
        try {
            XmlRpcClientConfigImpl configCliente = new XmlRpcClientConfigImpl();
            configCliente.setServerURL(new URL(URL_SERVIDOR));
            cliente = new XmlRpcClient();
            cliente.setConfig(configCliente);
        } catch (Exception exception) {
            System.out.println("Erro ao configurar cliente XML-RPC: " + exception.getMessage());
        }
    }

    public int somar(int x, int y) throws Exception {
        Object[] parametros = new Object[]{x, y};
        Object resultado = cliente.execute("Calc.adicao", parametros);
        return (Integer) resultado;
    }

    public int subtrair(int x, int y) throws Exception {
        Object[] parametros = new Object[]{x, y};
        Object resultado = cliente.execute("Calc.subtracao", parametros);
        return (Integer) resultado;
    }

    public int multiplicar(int x, int y) throws Exception {
        Object[] parametros = new Object[]{x, y};
        Object resultado = cliente.execute("Calc.multiplicacao", parametros);
        return (Integer) resultado;
    }

    public int dividir(int x, int y) throws Exception {
        Object[] parametros = new Object[]{x, y};
        Object resultado = cliente.execute("Calc.divisao", parametros);
        return (Integer) resultado;
    }

    public static void main(String[] args) {
        try {
            ClienteRPC client = new ClienteRPC();
            System.out.println("O resultado da soma é: " + client.somar(2, 3));
            System.out.println("O resultado da subtração é: " + client.subtrair(5, 2));
            System.out.println("O resultado da multiplicação é: " + client.multiplicar(3, 4));
            System.out.println("O resultado da divisão é: " + client.dividir(10, 2));
        } catch (Exception e) {
            System.out.println("Erro durante execução: " + e.getMessage());
        }
    }
}
