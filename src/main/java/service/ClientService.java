package service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import bo.Client;
import dao.ClientDAO;
import dto.ClientDTO;
import exception.ClientNotFoundException;

public class ClientService implements ClientServiceInterface {
	
	private ClientDAO dao = new ClientDAO();

	@Override
    public List<ClientDTO> retreive() {
        List<Client> clients = dao.findAll(); 
        // accumuler client en List clientdto
        return clients.stream()
                      .map(this::fromClient)
                      .collect(Collectors.toList());
    } 
	@Override
	public void create(ClientDTO clientdto) {
		dao.create(this.toClient(clientdto));
		
	}

	@Override
	public void update(ClientDTO clientdto, int id) {
		Optional<Client> client=Optional.ofNullable(dao.findById(id));
		if (client.isPresent())
		 {
			Client C=this.toClient(clientdto);
			C.setId(id);
			dao.update(C);
		}
	}
	
	@Override
	public boolean delete(int id) {
		Client client = dao.findById(id);
		if (client != null) {
			if (client.getCommandes() != null && !client.getCommandes().isEmpty()) {
				System.out.println("Impossible : ce client a déjà passé des commandes.");
				return false;
			}
			return dao.delete(client);
		}
		return false;
	}

	@Override
	public ClientDTO getClientDTO(int id) {
		Optional<Client> client=Optional.ofNullable(dao.findById(id));
		if (client.isPresent()) return this.fromClient(client.get());
		else 
			throw new ClientNotFoundException("Client introuvable! Il faut choisir un autre Id.");
	}
	
	public List<ClientDTO> getClientDTOName(String name) {
		List<ClientDTO> clients= dao.findByName(name).stream()
				.map(this::fromClient)
				.collect(Collectors.toList());
		if (!clients.isEmpty()) return clients;
		else 
			throw new ClientNotFoundException("Client introuvable! Il faut choisir un autre nom.");
	}
	
	public Client toClient(ClientDTO clientdto) {
		Client client=new Client();
		client.setId(clientdto.getId());
		client.setNom(clientdto.getNom());
		client.setCapital(clientdto.getCapital());
		client.setAdresse(clientdto.getAdresse());
		return client;
	}
	public ClientDTO fromClient(Client client) {
		ClientDTO clientdto=new ClientDTO();
		clientdto.setId(client.getId());
		clientdto.setNom(client.getNom());
		clientdto.setCapital(client.getCapital());
		clientdto.setAdresse(client.getAdresse());
		
		return clientdto;
	}


}
