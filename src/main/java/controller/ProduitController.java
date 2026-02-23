package controller;

import java.util.List;
import dto.ProduitDTO;
import service.ProduitService;

public class ProduitController {
	public List<ProduitDTO> getAllProduit(){
		ProduitService produitservice=new ProduitService();
		return produitservice.retreive();
	}
	public void decrease_stock(){
		ProduitService produitservice=new ProduitService();
		  produitservice.decrease_stock();
	}

	public void ajouterProduit(ProduitDTO produitdto) {
		ProduitService produitservice = new ProduitService();
		produitservice.create(produitdto);
	}

	public void modifierProduit(ProduitDTO produitdto, int id) {
		ProduitService produitservice = new ProduitService();
		produitservice.update(produitdto, id);
	}

	public boolean supprimerProduit(int id) {
		ProduitService produitservice = new ProduitService();
		return produitservice.delete(id);
	}

	public ProduitDTO getProduitDTO(int id) {
		ProduitService produitservice = new ProduitService();
		return produitservice.getProduitDTO(id);
	}
	
	public List<ProduitDTO> getProduitDTOName(String nom) {
	    return new ProduitService().getProduitDTOName(nom);
	}
}
