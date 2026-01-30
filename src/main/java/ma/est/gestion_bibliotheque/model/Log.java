package ma.est.gestion_bibliotheque.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Log {
	private Integer id;
	private LocalDateTime dateAction;
	private String utilisateurLogin;
	private String action;
	private String details;
	
	public Log() {
		this.dateAction = LocalDateTime.now();
	}
	
	public Log(String utilisateurLogin, String action, String details) {
        this();
        this.utilisateurLogin = utilisateurLogin;
        this.action = action;
        this.details = details;
	}
	
	public Log(Integer id, LocalDateTime dateAction, String utilisateurLogin, 
            String action, String details) {
     this.id = id;
     this.dateAction = dateAction;
     this.utilisateurLogin = utilisateurLogin;
     this.action = action;
     this.details = details;
	}
	
	public Integer getId() {
        return id;
    }
	
	public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getDateAction() {
        return dateAction;
    }

    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
    }

    public String getUtilisateurLogin() {
        return utilisateurLogin;
    }

    public void setUtilisateurLogin(String utilisateurLogin) {
        this.utilisateurLogin = utilisateurLogin;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
    
    public String getDateFormatee() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dateAction.format(formatter);
    }

    @Override
    public String toString() {
        return "[" + getDateFormatee() + "] " + utilisateurLogin + 
               " - " + action + " : " + details;
    }
}
