package br.com.senai.s042;

import br.com.senai.s042.stubclasses.Operacoes;
import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;

public class ConsumoSoma {
    public static void main(String[] args) throws MalformedURLException {
        final String WSOL = "http://localhost:8080/calculadora/subtracao?wsdl";
        final String TARGET = "http://service.s042.senai.com.br/";
        final String NAME = "SubtracaoService";

        URL url = new URL(WSOL);
        QName qName = new QName(TARGET , NAME);
        Service service = Service.create(url , qName);

        Operacoes subtracaoNum = service.getPort(Operacoes.class);
        double sub1 = subtracaoNum.calcular(15, 23);
        System.out.println(sub1);
    }

}

