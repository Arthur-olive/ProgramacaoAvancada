package com.meta;

public class ClienteRPC {

    private static final String URL_SERVIDOR = "http://localhost:8185";
    private XmlRpcClient cliente;

    public ClienteRPC() {
        try {
            XmlRpcClientConfigImpl configCliente = new XmlClientConfigImp();
            configCliente.setServerURL(new (URL_SERVIDOR));
            cliente = new XmlRpcClient();
            cliente.setConfig(configCliente);
        } catch (Exception exception) {
            System.out.println("JavaServer: " + exception);
        }
    }

    public int somar(int x, int y) throws Exception {
        Object[] parametros = new Object[]{new Integer(x), new Integer(y)};
        Integer resultado = (Integer) cliente.execute("Calc.adicao", parametros);
        return resultado;
    }

    public int subtrair(int x, int y) throws Exception {
        Object[] parametros = new Object[]{new Integer(x), new Integer(y)};
        Integer resultado = (Integer) cliente.execute("Calc.subtracao", parametros);
        return resultado;
    }

    public int multiplicar(int x, int y) throws Exception {
        Object[] parametros = new Object[]{new Integer(x), new Integer(y)};
        Integer resultado = (Integer) cliente.execute("Calc.multiplicacao", parametros);
        return resultado;
    }

    public int dividir(int x, int y) throws Exception {
        Object[] parametros = new Object[]{new Integer(x), new Integer(y)};
        Integer resultado = (Integer) cliente.execute("Calc.divisao", parametros);
        return resultado;
    }

    public static void main(String[] args) throws Exception {
        ClienteRPC client = new ClienteRPC();
        System.out.println("O resultado da soma é: " + client.somar(2, 3));

    }
}
