package controller;

import java.util.List;

import dto.ClientDTO;
import service.ClientService;

public class ClientController {
	public List<ClientDTO> getAllClient() {
		ClientService clientservice=new ClientService();
		return clientservice.retreive();
	}
	
	public void ajouterClient(ClientDTO clientdto) {
		ClientService clientservice=new ClientService();
		clientservice.create(clientdto);
	
	}
	public void modifierClient(ClientDTO clientdto, int id) {
		ClientService clientservice=new ClientService();
		clientservice.update(clientdto, id);
	
	}
	public boolean supprimerClient(int id) {
		ClientService clientservice=new ClientService();
		return clientservice.delete(id);
	
	}
	public ClientDTO getClientDTO(int id) {
		ClientService clientservice=new ClientService();
		return clientservice.getClientDTO(id);
		
	}
	
	public List<ClientDTO> getClientDTOName(String name) {
		ClientService clientservice=new ClientService();
		return clientservice.getClientDTOName(name);
		
	}
}
