package tn.esprit.mayssemmannai4cce18.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.mayssemmannai4cce18.Domain.CategorieVehicule;
import tn.esprit.mayssemmannai4cce18.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    // Spring Data derived query (Keyword): the entity field is named `categorie`.
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    // Spring Data derived query (Keywords): categorie + tarifJournalier BETWEEN.
    List<Vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie,
            BigDecimal minPrice,
            BigDecimal maxPrice);

   //List<Vehicule> findByCategorieAndAgenceNom(@param("cat"categorivehicule categorie,string nimAgznce);
    //  @Query("""
   //            SELECT v FROM Vehicule v
   //            JOIN v.agence a
   //            WHERE v.categorie = ?1
   //            AND a.nom = ?2---->AND v.agence.nom=nomagenc
   //            """)
    @Query("""
            SELECT v FROM Vehicule v
            JOIN v.agence a
            WHERE v.categorie = ?1
            AND a.nom = ?2
            """)
    List<Vehicule> findByCategorieAndAgenceNom(
            CategorieVehicule categorie,
            String nomAgence);

    @Query("""
            SELECT DISTINCT v FROM Vehicule v
            WHERE v.categorie = :categorie
            AND v.agence.nom = :nomAgence
            """)
    List<Vehicule> findByCategorieAndAgenceNomUsingPath(
            @Param("categorie") CategorieVehicule categorie,
            @Param("nomAgence") String nomAgence);

    @Query("""
            SELECT v
            FROM Vehicule v
            JOIN v.reservations r
            JOIN r.client c
            WHERE c.email = :email
            """)
    List<Vehicule> findVehiculesByClientEmail(@Param("email") String email);

    @Query("""
            SELECT DISTINCT v FROM Vehicule v
            WHERE EXISTS (
                SELECT r FROM Reservation r
                WHERE r.vehicule = v
                AND r.client.email = :email
            )
            """)
    List<Vehicule> findVehiculesByClientEmailUsingExists(@Param("email") String email);

  //2eme methode:   WHERE c.email = :email---->wherer r.client.emaail=:email  -----remove JOIN r.client ccomment retounrer objet d


}
