package com.parkinglot.parkinglot.entities;

import jakarta.persistence.*;

@Entity
@Table(name="carPhoto")

public class CarPhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    String filename;
    String fileType;

    @Lob
    private byte[] fileContent;

    @OneToOne
    private Car car;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public byte[] getFileContent() {
        return fileContent;
    }

    public void setFileContent(byte[] fileContent) {
        this.fileContent = fileContent;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }
}
