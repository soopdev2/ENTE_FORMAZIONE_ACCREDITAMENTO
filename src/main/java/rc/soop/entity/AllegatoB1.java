/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author srotella
 */
@Entity
@Table(name = "allegato_b1")
public class AllegatoB1 {

    @Id
    private String username;

    String idAllegatoB1, allegatocv, allegatodr, allegatob1;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAllegatocv() {
        return allegatocv;
    }

    public void setAllegatocv(String allegatocv) {
        this.allegatocv = allegatocv;
    }

    public String getAllegatodr() {
        return allegatodr;
    }

    public void setAllegatodr(String allegatodr) {
        this.allegatodr = allegatodr;
    }

    public String getAllegatob1() {
        return allegatob1;
    }

    public void setAllegatob1(String allegatob1) {
        this.allegatob1 = allegatob1;
    }

    public String getIdAllegatoB1() {
        return idAllegatoB1;
    }

    public void setIdAllegatoB1(String idAllegatoB1) {
        this.idAllegatoB1 = idAllegatoB1;
    }

}
