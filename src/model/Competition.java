package model;

import java.sql.Date;

public class Competition {

    private int idCompetition;
    private String nomCompetition;
    private Date dateCompetition;
    private String lieu;
    private int idDiscipline;

    public Competition() {
    }

    public Competition(int idCompetition, String nomCompetition, Date dateCompetition, String lieu, int idDiscipline) {
        this.idCompetition = idCompetition;
        this.nomCompetition = nomCompetition;
        this.dateCompetition = dateCompetition;
        this.lieu = lieu;
        this.idDiscipline = idDiscipline;
    }

    public int getIdCompetition() {
        return idCompetition;
    }

    public void setIdCompetition(int idCompetition) {
        this.idCompetition = idCompetition;
    }

    public String getNomCompetition() {
        return nomCompetition;
    }

    public void setNomCompetition(String nomCompetition) {
        this.nomCompetition = nomCompetition;
    }

    public Date getDateCompetition() {
        return dateCompetition;
    }

    public void setDateCompetition(Date dateCompetition) {
        this.dateCompetition = dateCompetition;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public int getIdDiscipline() {
        return idDiscipline;
    }

    public void setIdDiscipline(int idDiscipline) {
        this.idDiscipline = idDiscipline;
    }
}