package com.actiontracker;

/** import javax.persistence.Entity;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

import jakarta.persistence.IdClass;

@Entity
**/
public class Document {
    /** 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false, nullable = false)
    private Long id;
    public String name;

    public Long getId(){
        return id;
    }
   
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    } **/
}
