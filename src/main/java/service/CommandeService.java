package service;

import java.util.List;
import java.util.stream.Collectors;

import bo.Commande;
import bo.Ligne_Commande;
import dao.CommandeDAO;
import dto.ClientDTO;
import dto.CommandeDTO;
import dto.Ligne_CommandeDTO;
import dto.ProduitDTO;

public class CommandeService {
	private static CommandeDTO cmd;
	
	public static CommandeDTO createCommandDTO() {
		if (cmd==null) cmd=new CommandeDTO();
		return cmd;
	}
	
	public CommandeDTO getCommandeDTO() {
		return cmd;
	}
	
	public void addLigne(Ligne_CommandeDTO ligne) {
		cmd.getLignes().add(ligne);
		float total=0;
		for(Ligne_CommandeDTO l:cmd.getLignes()) {
			total+=l.getSous_total(); //recalcule le total
		}
		cmd.setTotal(total);
	}
	
	public void addClient(ClientDTO dto) {
		cmd.setClient(dto);
	}
	public void save(CommandeDTO commandedto) {
		new CommandeDAO().create(this.toCommande(commandedto));
		
	}
	public Commande toCommande(CommandeDTO commandedto) {
		Commande commande=new Commande();
		commande.setDatecmd(commandedto.getDatecmd());
		
		commande.setClient(new ClientService().toClient(commandedto.getClient()));
		
		commande.setLignes(commandedto.getLignes().stream().map(ldto->new Ligne_CommandeService().toLigne(ldto)).collect(Collectors.toList()));
		commande.setTotal(commandedto.getTotal());
		return commande;
	}
	public List<CommandeDTO> retreive() {
	    List<Commande> commandes = new CommandeDAO().retreive();
	    if (commandes == null) return new java.util.ArrayList<>();
	    
	    // Convertit la liste de BO en liste de DTO
	    return commandes.stream()
	            .map(this::fromCommande)
	            .collect(java.util.stream.Collectors.toList());
	}

	public CommandeDTO fromCommande(Commande c) {
	    CommandeDTO dto = new CommandeDTO();
	    dto.setIdcmd(c.getIdcmd());
	    dto.setDatecmd(c.getDatecmd());
	    
	    if (c.getClient() != null) {
	        ClientDTO clientDTO = new ClientDTO();
	        clientDTO.setId(c.getClient().getId());
	        clientDTO.setNom(c.getClient().getNom());
	        dto.setClient(clientDTO);
	    }
	    
	    List<Ligne_CommandeDTO> listLignesDto = new java.util.ArrayList<>();
	    float total = 0;
	    
	    if (c.getLignes() != null) {
	        for(Ligne_Commande l : c.getLignes()) {
	            Ligne_CommandeDTO ligneDto = new Ligne_CommandeDTO();
	            ligneDto.setIdligne(l.getIdligne());
	            ligneDto.setQuantite(l.getQuantite());
	            
	            if (l.getProduit() != null) {
	            	
	                ProduitDTO pDto = new ProduitDTO();
	                pDto.setId(l.getProduit().getId());
	                pDto.setLibelle(l.getProduit().getLibelle());
	                pDto.setPrix(l.getProduit().getPrix());
	                ligneDto.setProduit(pDto);
	                //sous total
	                float sousTotal = l.getProduit().getPrix() * l.getQuantite();
	                ligneDto.setSous_total(sousTotal);
	                total += sousTotal;
	            }
	            listLignesDto.add(ligneDto);
	        }
	    }
	    
	    dto.setLignes(listLignesDto);
	    dto.setTotal(total);
	    
	    return dto;
	}
	
	public void initialiserCommande() {
		cmd=null;
		createCommandDTO();
	}

}
