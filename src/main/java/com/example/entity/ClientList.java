
package com.example.entity;

import javax.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "clients", namespace = "http://example.com/clients")
@XmlAccessorType(XmlAccessType.FIELD)
public class ClientList {
    @XmlElement(name = "client")
    private List<Client> clients;

    public ClientList() {}

    public ClientList(List<Client> clients) {
        this.clients = clients;
    }

    public List<Client> getClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }
}
