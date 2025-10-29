package com.sgtm.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "client")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Client {
    @Id
    @SequenceGenerator(name = "client_sequence", sequenceName = "client_sequence", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "client_sequence")
    @Column(nullable = false, updatable = false)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String surname;
    @Column(nullable = false, unique = true, length = 9)
    private String nifCif;
    @Column(nullable = false)
    private int tlf;
    @Column(nullable = false)
    private String street;
    @Column(nullable = false)
    private int streetNumber;
    private String floorDoor;
    @Column(nullable = false)
    private int postalCode; 
    @Column(nullable = false)
    private String city;
    private String observations;

    public Client(String name, String surname, String nifCif, int tlf,
              String street, int streetNumber, String floorDoor,
              int postalCode, String city, String observations) {
    this.name = name;
    this.surname = surname;
    this.nifCif = nifCif;
    this.tlf = tlf;
    this.street = street;
    this.streetNumber = streetNumber;
    this.floorDoor = floorDoor;
    this.postalCode = postalCode;
    this.city = city;
    this.observations = observations;
}

}
