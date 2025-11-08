
package com.example.service;

import com.example.entity.Client;
import com.example.entity.ClientList;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.List;

public class XMLService {

    public void marshallClientsToFile(List<Client> clients, String filePath) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(ClientList.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

        ClientList clientList = new ClientList(clients);
        marshaller.marshal(clientList, new File(filePath));
    }

    public String marshallClientsToString(List<Client> clients) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(ClientList.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

        ClientList clientList = new ClientList(clients);
        StringWriter writer = new StringWriter();
        marshaller.marshal(clientList, writer);
        return writer.toString();
    }

    public List<Client> unmarshallClientsFromFile(String filePath) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(ClientList.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        ClientList clientList = (ClientList) unmarshaller.unmarshal(new File(filePath));
        return clientList.getClients();
    }

    public List<Client> unmarshallClientsFromString(String xmlString) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(ClientList.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        ClientList clientList = (ClientList) unmarshaller.unmarshal(new StringReader(xmlString));
        return clientList.getClients();
    }
}
