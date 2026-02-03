package net.ista2025.bac2IFI;

import java.time.LocalDate;

enum StatutFacture{
    NON_PAYEE,
    PARTIELLE,
    PAYEE,
}
enum StatutPayement{
    ABOUTI,
    ECHEC,
    ANNULE,
}
//Creation de la classe etudiant
//1.creer la class
class Etudiant{
    //2.creer les attributs
    //Etudiant(numero0rdre,matricule,nomComplet
    //numeroTelephone,promotion
    private static int numero0rdre;
    //private:visibilite des attributs il y'a aussi protected et public
    private static String matricule;
    private static String nomComplet;
    private static String numeroTelephone;
    private static String promotion;
    private static String filiere;
    private int NumeroOrdre;

    //3.creer le constructeur
    public Etudiant(int numero0rdre,String matricule,String nomComplet,String numeroTelephone,String promotion,String filiere){
        this.numero0rdre = numero0rdre;
        this.matricule = matricule;
        this.nomComplet = nomComplet;
        this.numeroTelephone = numeroTelephone;
        this.promotion = promotion;
        this.filiere = filiere;
    }
    //4.creer les getters et setters
    //getter pour recuperer ou afficher les valeurs
    //setter pour modifier les valeurs

    int getNumero0rdre(){
        return numero0rdre;
    }
    public void setNumero0rdre(int Numero0rdre){
        this.NumeroOrdre = numero0rdre;
    }

    String getMatricule(){
        return matricule;
    }
    public void setmatricule(String matricule){
        this.matricule = matricule;
    }

    String getNomComplet(){
        return nomComplet;
    }
    public void setnomComplet(String nomComplet){
        this.nomComplet = nomComplet;
    }

    String getNumeroTelephone(){
        return numeroTelephone;
    }
    public void setnumeroTelephone(String numeroTelephone){
        this.numeroTelephone = numeroTelephone;
    }

    String getPromotion(){
        return promotion;
    }
    public void setpromotion(String promotion ){
        this.promotion = promotion;
    }

    String getFiliere(){
        return filiere;
    }public void setfiliere(String filiere){
        this.filiere = filiere;
    }
}
class Facture{
    private static String id;
    private static String periode;
    private static double montantTotal;
    private static double montantPaye;
    private static StatutFacture statut;
    private static String etudiantId;

    public Facture(String id,String periode,double montantTotal,double montantPaye,StatutFacture statut,String etudiantId){
        this.id = id;
        this.montantTotal = montantTotal;
        this.montantPaye = montantPaye = 0;
        this.statut = statut.NON_PAYEE;
        this.etudiantId = etudiantId;
    }

    String getId(){
        return id;
    }

    public static void setId(String id) {
        Facture.id = id;
    }

    String getPeriode(){
        return periode;
    }

    public static void setPeriode(String periode) {
        Facture.periode = periode;
    }

    double getMontantTotal(){
        return montantTotal;
    }

    public static void setMontantTotal(double montantTotal) {
        Facture.montantTotal = montantTotal;
    }

    double getMontantPaye(){
        return montantPaye;
    }

    public static void setMontantPaye(double montantPaye) {
        Facture.montantPaye = montantPaye;
    }

    StatutFacture getStatut(){
        return statut;
    }

    public static void setStatut(StatutFacture statut) {
        Facture.statut = statut;
    }
    String getEtudiant(){
        return etudiantId;
    }
    public static void setEtudiantId(String etudiantId){
        Facture.etudiantId = etudiantId;
    }
}
class Paiement{
    private static String id;
    private static LocalDate date;
    private static double montant;
    private static String methode;
    private static String statut;
    private static String referencePovider;
    private static String factureId;
    private final String ReferenceProvider;

    public Paiement(String id,LocalDate date,double montant,String methode,String statut,String referencePovider,String factureId){
        this.id = id;
        this.date = date;
        this.montant = montant;
        this.methode = methode;
        this.statut = statut;
        this.ReferenceProvider = referencePovider;
        this.factureId = factureId;
    }

    public static String getId() {
        return id;
    }

    public static void setId(String id) {
        Paiement.id = id;
    }

    public static LocalDate getDate() {
        return date;
    }

    public static void setDate(LocalDate date) {
        Paiement.date = date;
    }

    public static double getMontant() {
        return montant;
    }

    public static void setMontant(double montant) {
        Paiement.montant = montant;
    }

    public static String getMethode() {
        return methode;
    }

    public static void setMethode(String methode) {
        Paiement.methode = methode;
    }

    public static String getStatut() {
        return statut;
    }

    public static void setStatut(String statut) {
        Paiement.statut = statut;
    }

    public static String getReferencePovider() {
        return referencePovider;
    }

    public static void setReferencePovider(String referencePovider) {
        Paiement.referencePovider = referencePovider;
    }

    public static String getFactureId() {
        return factureId;
    }

    public static void setFactureId(String factureId) {
        Paiement.factureId = factureId;
    }
}
class PaymentRequest{
    private static String paiementId;
    private static double montant;
    private static String compte;

    public PaymentRequest(String paiementId,double montant,String compte){
        PaymentRequest.paiementId = paiementId;
        PaymentRequest.montant = montant;
        PaymentRequest.compte = compte;


    }

    public static String getPaiementId() {
        return paiementId;
    }

    public static void setPaiementId(String paiementId) {
        PaymentRequest.paiementId = paiementId;
    }

    public static double getMontant() {
        return montant;
    }

    public static void setMontant(double montant) {
        PaymentRequest.montant = montant;
    }

    public static String getCompte() {
        return compte;
    }

    public static void setCompte(String compte) {
        PaymentRequest.compte = compte;
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

    }
}
