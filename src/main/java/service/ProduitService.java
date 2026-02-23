package service;

import java.util.List;
import java.util.stream.Collectors;
import bo.Produit;
import dao.ProduitDAO;
import dto.CommandeDTO;
import dto.Ligne_CommandeDTO;
import dto.ProduitDTO;

public class ProduitService implements ProduitServiceInterface{
	private final ProduitDAO dao = new ProduitDAO();

	@Override
	public List<ProduitDTO> retreive() {
		 List<ProduitDTO> produitdtos=new ProduitDAO().retreive().stream()
				 .map(p->fromProduit(p)).collect(Collectors.toList());
		 return produitdtos;
	}
	public void create(ProduitDTO produitdto) {
		dao.create(this.toProduit(produitdto));
	}

	public void update(ProduitDTO produitdto, int id) {
		Produit p = dao.findById(id);
		if (p != null) {
			Produit produitMAJ = this.toProduit(produitdto);
			produitMAJ.setId(id);
			dao.update(produitMAJ);
		} else {
			throw new RuntimeException("Produit introuvable,Impossible de modifier.");
		}
	}
	
	public boolean delete(int id) {
		Produit p = dao.findById(id);
		if (p != null) {
			if (p.getLignes() != null && !p.getLignes().isEmpty()) {
				System.out.println("Impossible : ce produit est dans une commande.");
				return false; 
			}
			return dao.delete(p);
		}
		return false;
	}

	public ProduitDTO getProduitDTO(int id) {
		Produit p = dao.findById(id);
		if (p != null) {
			return this.fromProduit(p);
		} else {
			throw new RuntimeException("Produit introuvable ");
		}
	}
	
	public List<ProduitDTO> getProduitDTOName(String nom) {
	    return dao.findByName(nom).stream()
	              .map(this::fromProduit)
	              .collect(java.util.stream.Collectors.toList());
	}
	
	public ProduitDTO fromProduit(Produit produit) {
		ProduitDTO produitdto=new ProduitDTO();
		produitdto.setId(produit.getId());
		produitdto.setQtstock(produit.getQtstock());
		produitdto.setLibelle(produit.getLibelle());
		produitdto.setPrix(produit.getPrix());
		
		return produitdto;
		
		
	}
	public Produit toProduit(ProduitDTO produitdto) {
		Produit produit=new Produit();
		produit.setId(produitdto.getId());
		produit.setQtstock(produitdto.getQtstock());
		produit.setLibelle(produitdto.getLibelle());
		produit.setPrix(produitdto.getPrix());
		
		return produit;
		
		
	}
	public void decrease_stock() {
		CommandeDTO cmd=new CommandeService().getCommandeDTO();
		for(Ligne_CommandeDTO l:cmd.getLignes()) {
			ProduitDTO p=l.getProduit();
			p.setQtstock(p.getQtstock()-l.getQuantite());
			new ProduitDAO().update(this.toProduit(p));
		}
		
	}
}
